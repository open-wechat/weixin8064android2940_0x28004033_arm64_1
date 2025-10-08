package com.tencent.mm.plugin.magicbrush.fs;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes8.dex */
public final class s implements b {

    /* renamed from: a, reason: collision with root package name */
    public final String f139263a;

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f139264b;

    /* renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f139265c;

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f139266d;

    /* renamed from: e, reason: collision with root package name */
    public final ReentrantReadWriteLock f139267e;

    public s(String customName) {
        kotlin.jvm.internal.o.g(customName, "customName");
        this.f139263a = customName;
        this.f139264b = new ConcurrentHashMap();
        this.f139265c = new ConcurrentHashMap(100);
        this.f139267e = new ReentrantReadWriteLock();
    }

    public a a(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        return (a) b(new r(this, str));
    }

    public final Object b(di5.a aVar) {
        ReentrantReadWriteLock.ReadLock lock = this.f139267e.readLock();
        lock.lock();
        try {
            return aVar.invoke();
        } finally {
            lock.unlock();
        }
    }

    public final Object c(di5.a aVar) {
        ReentrantReadWriteLock reentrantReadWriteLock = this.f139267e;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i16 = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i17 = 0; i17 < readHoldCount; i17++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            return aVar.invoke();
        } finally {
            while (i16 < readHoldCount) {
                lock.lock();
                i16++;
            }
            writeLock.unlock();
        }
    }
}
