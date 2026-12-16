package com.Calendar; 
import java.util.Scanner;

public class JavaCalendar {
	
	public static void show(int day)
	{
		
		switch(day)
        {
        case 1:
            System.out.println("WeekDay: MONDAY");
            break;
        case 2:
        	System.out.println("WeekDay: TUESDAY");
             break;
        case 3:
        	System.out.println("WeekDay: WEDNESDAY");
             break;
        case 4:
        	System.out.println("WeekDay: THURSDAY");
              break;
        case 5:
        	System.out.println("WeekDay: FRIDAY");
              break;
        case 6:
        	System.out.println("WeekDay: SATURDAY");
             break;
        default:
        	System.out.println("WeekDay: SUNDAY");
        }

	}
	
	public static int calc(int dd, int mm, int yy)
	{
		
		int d;
		
		if(yy > 2023)
        {
            d = dd;
            mm--;
            
            if((yy%400 == 0) || (yy%100!=0 && yy%4==0))
            {
                switch(mm)
                {
                    case 0:
                        break;
                        
                    case 1:
                        d+=31;
                        break;
                        
                    case 2:
                        d+=60;
                        break;
                        
                    case 3:
                        d+=91;
                        break;
                        
                    case 4:
                        d+=121;
                        break;
                        
                    case 5:
                        d+=152;
                        break;
                        
                    case 6:
                        d+=182;
                        break;
                        
                    case 7:
                        d+=213;
                        break;
                        
                    case 8:
                        d+=244;
                        break;
                        
                    case 9:
                        d+=274;
                        break;
                        
                    case 10:
                        d+=305;
                        break;
                        
                    default:
                        d+=335;
                }
            }
            
            else
            {
                switch(mm)
                {
                    case 0:
                        break;
                        
                    case 1:
                        d+=31;
                        break;
                        
                    case 2:
                        d+=59;
                        break;
                        
                    case 3:
                        d+=90;
                        break;
                        
                    case 4:
                        d+=120;
                        break;
                        
                    case 5:
                        d+=151;
                        break;
                        
                    case 6:
                        d+=181;
                        break;
                        
                    case 7:
                        d+=212;
                        break;
                        
                    case 8:
                        d+=243;
                        break;
                        
                    case 9:
                        d+=273;
                        break;
                        
                    case 10:
                        d+=304;
                        break;
                        
                    default:
                        d+=334;
               }
            }
            
            for(yy--; yy > 2023; yy--)
            {
              if((yy%400 == 0) || (yy%100!=0 && yy%4==0))
                    d+=366;
                else
                    d+=365;
            }
                d%=7;
                
        }
		
        else
        {
            d = 0;
            int mon = 12-mm;
                   
            	   switch(mon)
                   {   
                       case 0:
                            d = 31-dd;
                            break;
                            
                       case 1:                            
                            d+=61-dd;
                            break;
                            
                       case 2:                            
                            d+=92-dd;
                            break;
                            
                       case 3:                        
                            d+=122-dd;
                            break;
                            
                       case 4:                            
                            d+=153-dd;
                            break;
                            
                       case 5:                        
                            d+=184-dd;
                            break;
                            
                       case 6:                            
                            d+=214-dd;
                            break;
                            
                       case 7:                            
                            d+=245-dd;
                            break;
                            
                       case 8:                            
                            d+=275-dd;
                            break;
                            
                       case 9:                            
                            d+=306-dd;
                            break;                     
                      }
                
                if((yy%400 == 0)||(yy%100!=0 && yy%4==0))
                        {
                           if(mon == 10)
                            {
                                d+=335-dd;
                            
                            }    
                           else if(mon == 11)
                           {
                            d+=366-dd;
                           }
                           
                        }
                        else
                        {
                           if(mon == 10)
                            {
                                d+=334-dd;
                            
                            }    
                           
                           else if(mon == 11)
                           {
                            d+=365-dd;
                           }
                           
                        }
           
	            for( yy++; yy < 2024; yy++ )
		          {
		              if(( yy%400 == 0 ) || ( yy%100!=0 && yy%4==0 ))
		                    d+=366;
		              else
		                    d+=365;
		          }
	            
		              d%=7;
		              d=-1*(d-7);           
                    
        }
		return d;

	}
	
	public static void weekDay()
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter day, month, year separated by ENTER:");
		int dd = sc.nextInt();
		int mm = sc.nextInt();
		int yy = sc.nextInt();
		
		if( yy < 0 || mm < 1 || mm > 12 || dd < 1 || dd > 31 )
        {
            System.out.println("Invalid Input!!");                  
            return;
        }
		
	    if( mm == 4 || mm == 6 || mm == 9 || mm == 11 )
	        {
	            if(dd > 30)
	            {
	                System.out.println("Invalid Input!!");
	                return;
	            }
	        }
	    
	    else if(mm == 2)
	    {
	        if(( yy%400 == 0 ) || ( yy%100!=0 && yy%4==0 ))
	          {
		           if( dd > 29 )
		           {
		               System.out.println("Invalid Input!!");
		               return;
		           }
	          }
	        
	        else
	           {
	             if( dd > 28 )
	                {
	                    System.out.println("Invalid Input!!");
	                    return;
	                }
	           }
	    }
	    
	   int day = calc(dd, mm, yy);
	   show(day);
	   	    	    
	}
	

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		int choice = 1;
		
		do {
			weekDay();
			System.out.println("Do you want to continue:\n1. Yes\n2. No");
			choice = sc.nextInt();
			
		} while(choice == 1);
		
		if(choice == 2)
            System.out.println("Thank You for using the App...");
        else
            System.out.println("Wrong Choice!!, Execute again...");
		
		
		sc.close();

	}

}
