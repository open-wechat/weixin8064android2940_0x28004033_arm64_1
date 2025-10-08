package com.tencent.mm.plugin.appbrand.utils;

/* loaded from: classes10.dex */
public final class i4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final Runnable f85233d;

    /* renamed from: e, reason: collision with root package name */
    public volatile boolean f85234e;

    public i4(Runnable realRunnable) {
        kotlin.jvm.internal.o.g(realRunnable, "realRunnable");
        this.f85233d = realRunnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f85233d.run();
        this.f85234e = true;
    }
}
