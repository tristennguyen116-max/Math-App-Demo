package com.pluralsight;

public class Mathapp {
    public static void main(String[] args) {

        // Question 1:
        // declare variables here
        // then code solution
        // then use System.out.println() to display results
        // ex: System.out.println("The answer is " + answer);
        // REPEAT FOR NEXT EXERCISE

        // 1. Highest salary using Math.max()
        double bobSalary = 55000;
        double garySalary = 62000;
        double highestSalary = Math.max(bobSalary, garySalary);
        System.out.println("The highest salary is $" + highestSalary);

        // 2. Smallest price using Math.min()
        double carPrice = 25000;
        double truckPrice = 32000;
        double lowestPrice = Math.min(carPrice, truckPrice);
        System.out.println("The lowest price is $" + lowestPrice);

        // 3. Area of a circle (radius = 7.25)
        double radius = 7.25;
        double area = Math.PI * Math.pow(radius, 2);
        System.out.println("The area of the circle is " + area);

        // 4. Square root of 5.0
        double number = 5.0;
        double squareRoot = Math.sqrt(number);
        System.out.println("The square root of " + number + " is " + squareRoot);

        // 5. Distance between (5,10) and (85,50)
        double x1 = 5, y1 = 10;
        double x2 = 85, y2 = 50;
        double distance = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
        System.out.println("The distance between the points is " + distance);

        // 6. Absolute value of -3.8
        double value = -3.8;
        double absoluteValue = Math.abs(value);
        System.out.println("The absolute value is " + absoluteValue);

        // 7. Random number between 0 and 1
        double randomNumber = Math.random();
        System.out.println("Random number between 0 and 1: " + randomNumber);

        // 8. Minutes in 24 days + BONUS milliseconds
        int days = 24;
        int hoursPerDay = 24;
        int minutesPerHour = 60;
        int secondsPerMinute = 60;
        int millisecondsPerSecond = 1000;

        int totalMinutes = days * hoursPerDay * minutesPerHour;
        int totalMilliseconds = totalMinutes * secondsPerMinute * millisecondsPerSecond;

        System.out.println("Minutes in 24 days: " + totalMinutes);
        System.out.println("Milliseconds in 24 days: " + totalMilliseconds);

    }
}