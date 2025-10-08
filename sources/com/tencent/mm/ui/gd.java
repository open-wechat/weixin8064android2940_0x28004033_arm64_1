package com.tencent.mm.ui;

import java.util.concurrent.CountDownLatch;

/* loaded from: classes6.dex */
public final class gd implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f195532d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f195533e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f195534f;

    public gd(kotlin.jvm.internal.h0 h0Var, di5.a aVar, CountDownLatch countDownLatch) {
        this.f195532d = h0Var;
        this.f195533e = aVar;
        this.f195534f = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f195532d.f292782d = this.f195533e.invoke();
        this.f195534f.countDown();
    }
}
