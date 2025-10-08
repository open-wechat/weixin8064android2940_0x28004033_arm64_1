package com.tencent.matrix.lifecycle;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public final class p0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f34187d;

    public p0(Runnable runnable) {
        this.f34187d = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Runnable runnable = this.f34187d;
        i0 i0Var = runnable == null ? new i0("", System.currentTimeMillis()) : new i0(runnable.toString(), System.currentTimeMillis());
        p pVar = q0.f34193a;
        ConcurrentHashMap concurrentHashMap = q0.f34197e;
        Thread threadCurrentThread = Thread.currentThread();
        kotlin.jvm.internal.o.f(threadCurrentThread, "Thread.currentThread()");
        concurrentHashMap.put(threadCurrentThread, i0Var);
        runnable.run();
        Thread threadCurrentThread2 = Thread.currentThread();
        kotlin.jvm.internal.o.f(threadCurrentThread2, "Thread.currentThread()");
        concurrentHashMap.put(threadCurrentThread2, new i0("", System.currentTimeMillis()));
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (jCurrentTimeMillis2 > 500) {
            q0.f34193a.f34185d.invoke(toString(), Long.valueOf(jCurrentTimeMillis2));
        }
    }

    public String toString() {
        return this.f34187d.toString();
    }
}
