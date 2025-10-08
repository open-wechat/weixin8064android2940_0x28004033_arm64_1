package com.tencent.mm.plugin.appbrand.launching;

import java.util.concurrent.CountDownLatch;

/* loaded from: classes8.dex */
public class mb implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f79914d;

    public mb(pb pbVar, CountDownLatch countDownLatch) {
        this.f79914d = countDownLatch;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f79914d.countDown();
    }
}
