package com.tencent.mm.sdk.platformtools;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes7.dex */
public class c0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f181997a;

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f181998b = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    public final ConcurrentLinkedDeque f181999c = new ConcurrentLinkedDeque();

    /* renamed from: d, reason: collision with root package name */
    public final ReadWriteLock f182000d = new ReentrantReadWriteLock();

    /* renamed from: e, reason: collision with root package name */
    public volatile int f182001e;

    public c0(int i16) {
        if (!(i16 > 0)) {
            throw new IllegalArgumentException("sizeLimit <= 0".toString());
        }
        this.f181997a = i16;
    }

    public final void a() {
        ((ReentrantReadWriteLock) this.f182000d).writeLock().lock();
        try {
            this.f181998b.clear();
            this.f181999c.clear();
            this.f182001e = 0;
        } finally {
            ((ReentrantReadWriteLock) this.f182000d).writeLock().unlock();
        }
    }

    public final Object b(Object obj) {
        return this.f181998b.get(obj);
    }

    public final Object c(Object obj, di5.l generator) {
        kotlin.jvm.internal.o.g(generator, "generator");
        ConcurrentHashMap concurrentHashMap = this.f181998b;
        Object obj2 = concurrentHashMap.get(obj);
        if (obj2 != null) {
            return obj2;
        }
        ReadWriteLock readWriteLock = this.f182000d;
        ((ReentrantReadWriteLock) readWriteLock).writeLock().lock();
        try {
            Object obj3 = concurrentHashMap.get(obj);
            if (obj3 != null) {
                return obj3;
            }
            Object objInvoke = generator.invoke(obj);
            d(obj, objInvoke);
            return objInvoke;
        } finally {
            ((ReentrantReadWriteLock) readWriteLock).writeLock().unlock();
        }
    }

    public Object d(Object obj, Object obj2) {
        ((ReentrantReadWriteLock) this.f182000d).writeLock().lock();
        try {
            Object obj3 = this.f181998b.get(obj);
            while (this.f182001e >= this.f181997a && (!this.f181999c.isEmpty())) {
                Object objPoll = this.f181999c.poll();
                if (objPoll != null) {
                    this.f181998b.remove(objPoll);
                    this.f182001e = this.f181998b.size();
                }
            }
            int i16 = this.f182001e;
            int i17 = this.f181997a;
            this.f181999c.offer(obj);
            this.f181998b.put(obj, obj2);
            this.f182001e = this.f181998b.size();
            return obj3;
        } finally {
            ((ReentrantReadWriteLock) this.f182000d).writeLock().unlock();
        }
    }

    public final boolean e(Object obj) {
        ((ReentrantReadWriteLock) this.f182000d).writeLock().lock();
        try {
            boolean z16 = kotlin.jvm.internal.m0.c(this.f181998b).remove(obj) != null;
            this.f181999c.remove(obj);
            this.f182001e = this.f181998b.size();
            return z16;
        } finally {
            ((ReentrantReadWriteLock) this.f182000d).writeLock().unlock();
        }
    }
}
