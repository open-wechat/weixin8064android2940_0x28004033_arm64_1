package com.tencent.mm.plugin.appbrand.utils;

import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public final class y3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final Runnable f85368d;

    /* renamed from: e, reason: collision with root package name */
    public final Runnable f85369e;

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f85370f;

    /* renamed from: g, reason: collision with root package name */
    public final AtomicInteger f85371g;

    public y3(Runnable runnable, int i16, Runnable runnable2) {
        kotlin.jvm.internal.o.g(runnable, "runnable");
        this.f85368d = runnable;
        this.f85369e = runnable2;
        this.f85371g = new AtomicInteger(i16);
    }

    public void a() {
        StringBuilder sb6 = new StringBuilder("countdown, curCount: ");
        AtomicInteger atomicInteger = this.f85371g;
        sb6.append(atomicInteger.decrementAndGet());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.OneshotCancelableCountDownAbleRunnable", sb6.toString(), null);
        if (atomicInteger.get() <= 0) {
            run();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!(this.f85371g.get() <= 0)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.OneshotCancelableCountDownAbleRunnable", "run, reach0 is false, just return", null);
        } else if (this.f85370f) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.OneshotCancelableCountDownAbleRunnable", "run, hasRun", null);
        } else {
            this.f85368d.run();
            this.f85370f = true;
        }
    }
}
