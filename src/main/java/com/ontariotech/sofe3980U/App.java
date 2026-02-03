package com.ontariotech.sofe3980U;

import org.joda.time.LocalTime;

public class App 
{
	/**
	* Main program: The entry point of the program. It creates two binary variables, adds them and print the result.
	*
	* @param args: not used
	*/
    public static void main( String[] args )
    {
        LocalTime currentTime = new LocalTime();
        System.out.println("The current local time is: " + currentTime);

		Binary binary1=new Binary("00010001000");
        System.out.println( "First binary number is "+binary1.getValue());
		Binary binary2=new Binary("111000");
        System.out.println( "Second binary number is "+binary2.getValue());
		Binary sum= Binary.add(binary1,binary2);
		System.out.println( "Their summation is "+sum.getValue());

        System.out.println("Binary1 OR Binary2 = " + Binary.or(binary1,binary2).getValue());

        System.out.println("Binary1 AND Binary2 = " + Binary.and(binary1,binary2).getValue());

        System.out.println("Binary1 Multiplyed by Binary2 = " + Binary.multiply(binary1,binary2).getValue());


    }
}