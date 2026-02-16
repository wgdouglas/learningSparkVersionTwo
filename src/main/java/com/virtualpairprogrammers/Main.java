package com.virtualpairprogrammers;

import org.apache.log4j.Level;
import org.apache.log4j.Logger;
import org.apache.spark.SparkConf;
import org.apache.spark.api.java.JavaPairRDD;
import org.apache.spark.api.java.JavaRDD;
import org.apache.spark.api.java.JavaSparkContext;
import scala.Tuple2;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        List<String> inputData = new ArrayList<>();
        inputData.add("WARN: Tuesday 4 September 0405");
        inputData.add("WARN: Tuesday 4 September 0406");
        inputData.add("ERROR: Tuesday 4 September 0408");
        inputData.add("FATAL: Wednesday 5 September 1632");
        inputData.add("WARN: Saturday 8 September 1942");


        SparkConf sparConfiguration = new SparkConf().setAppName("startingSparkReview").setMaster("local[*]");

        JavaSparkContext spackContext = new JavaSparkContext(sparConfiguration);
        Logger.getLogger("org.apache").setLevel(Level.WARN);

        JavaRDD<String> myRdd = spackContext.parallelize(inputData);

        JavaPairRDD<String, String> stringJavaPairRDD = myRdd.mapToPair( rawdata -> {
            String[] logDataColumns = rawdata.split(":");
            String level = logDataColumns[0];
            String date = logDataColumns[1];

            return new Tuple2<>(level, date);
        });

        System.out.println("Pair RDD Logging: \n" + stringJavaPairRDD.collect());

        spackContext.close();

    }
}
