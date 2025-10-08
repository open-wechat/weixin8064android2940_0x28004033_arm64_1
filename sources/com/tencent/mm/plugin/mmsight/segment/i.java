package com.tencent.mm.plugin.mmsight.segment;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes12.dex */
public class i {

    /* renamed from: a */
    public LinkedBlockingQueue f140227a;

    /* renamed from: c */
    public final int f140229c;

    /* renamed from: d */
    public final Callable f140230d;

    /* renamed from: b */
    public volatile int f140228b = 0;

    /* renamed from: e */
    public final Lock f140231e = new ReentrantLock();

    public i(int i16, Callable callable) {
        this.f140229c = i16;
        this.f140227a = new LinkedBlockingQueue(i16);
        this.f140230d = callable;
    }

    public j a() throws Exception {
        j jVar;
        boolean z16 = x8.f182599a;
        SystemClock.elapsedRealtime();
        if (this.f140227a == null) {
            return null;
        }
        ((ReentrantLock) this.f140231e).lock();
        this.f140227a.size();
        LinkedBlockingQueue linkedBlockingQueue = this.f140227a;
        if (linkedBlockingQueue == null) {
            ((ReentrantLock) this.f140231e).unlock();
            return null;
        }
        if (!linkedBlockingQueue.isEmpty() || this.f140228b >= this.f140229c) {
            ((ReentrantLock) this.f140231e).unlock();
            jVar = (j) this.f140227a.poll(5L, TimeUnit.SECONDS);
        } else {
            this.f140228b++;
            ((ReentrantLock) this.f140231e).unlock();
            Callable callable = this.f140230d;
            if (callable == null) {
                throw new IllegalStateException("fetcher generator can not be null.");
            }
            SystemClock.elapsedRealtime();
            try {
                jVar = (j) callable.call();
                SystemClock.elapsedRealtime();
            } catch (Exception e16) {
                m2.n("FetcherPool", e16, " fetcher generater call error %s", e16.getMessage());
                throw e16;
            }
        }
        SystemClock.elapsedRealtime();
        return jVar;
    }

    public void b() {
        if (this.f140227a == null) {
            return;
        }
        Lock lock = this.f140231e;
        ((ReentrantLock) lock).lock();
        LinkedBlockingQueue linkedBlockingQueue = this.f140227a;
        if (linkedBlockingQueue == null) {
            ((ReentrantLock) lock).unlock();
            return;
        }
        try {
            try {
                Iterator it = linkedBlockingQueue.iterator();
                while (it.hasNext()) {
                    ((j) it.next()).release();
                }
            } catch (Exception e16) {
                m2.n("FetcherPool", e16, "destroy fetcher %s", e16.getMessage());
            }
        } finally {
            this.f140227a = null;
            ((ReentrantLock) lock).unlock();
        }
    }

    public void c(j jVar) {
        if (jVar == null) {
            m2.e("FetcherPool", "Null object can not be reused.", null);
            return;
        }
        LinkedBlockingQueue linkedBlockingQueue = this.f140227a;
        if (linkedBlockingQueue == null) {
            jVar.release();
        } else {
            if (linkedBlockingQueue.contains(jVar)) {
                throw new IllegalStateException("fetcher already in pool");
            }
            this.f140227a.offer(jVar);
        }
    }
}
