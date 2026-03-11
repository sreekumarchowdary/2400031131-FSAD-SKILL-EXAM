package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo 
{
 public static void main(String[] args) 
 {
  SessionFactory sf = new Configuration().configure().buildSessionFactory();
  Session session = sf.openSession();

  Transaction tx = session.beginTransaction();

  Delivery d = new Delivery(1,"Amazon","11-03-2026","Delivered");
  session.save(d);

  tx.commit();

  System.out.println("Record Inserted");

  session.beginTransaction();

  Query q = session.createQuery("delete from Delivery where id=?1");
  q.setParameter(1,1);

  int result = q.executeUpdate();

  session.getTransaction().commit();

  System.out.println("Record Deleted = "+result);

  session.close();
  sf.close();
 }
}