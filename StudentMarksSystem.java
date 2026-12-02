
package com.simo.javapractice;

import java.util.Scanner;

public class StudentMarksSystem {

    public static void main(String[] args) {

        double sum = 0.0;
        double average;
        String grade;

        Scanner input = new Scanner(System.in);

        System.out.println("Enter your name:");
        String name = input.nextLine();

        System.out.println("Enter your ID:");
        long id = input.nextLong();

        int courses;

        // Validate the number of courses
        do {
            System.out.println("Enter the number of courses:");
            courses = input.nextInt();

            if (courses <= 0) {
                System.out.println("Invalid number of courses! Try again.");
            }

        } while (courses <= 0);

        double[] result = new double[courses];

        // Enter and validate marks
        for (int i = 0; i < result.length; i++) {

            do {
                System.out.print("Enter result " + (i + 1) + ": ");
                result[i] = input.nextDouble();

                if (result[i] < 0 || result[i] > 100) {
                    System.out.println("Invalid mark! Enter a mark between 0 and 100.");
                }

            } while (result[i] < 0 || result[i] > 100);

            sum += result[i];
        }

        // Calculate average
        average = sum / courses;

        // Determine grade
        if (average >= 90) {
            grade = "A";
        } else if (average >= 80) {
            grade = "B";
        } else if (average >= 70) {
            grade = "C";
        } else if (average >= 60) {
            grade = "D";
        } else {
            grade = "F";
        }

        // Display report
        System.out.println("\n========== STUDENT REPORT ==========");
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Number of courses: " + courses);
        System.out.println("Total marks: " + sum);
        System.out.println("Average: " + average);
        System.out.println("Grade: " + grade);
        System.out.println("====================================");

        input.close();
    }
}
