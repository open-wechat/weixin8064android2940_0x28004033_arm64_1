package com.tencent.mm.plugin.appbrand.launching;

import java.util.concurrent.CountDownLatch;

/* loaded from: classes8.dex */
public class ob implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f79991d;

    public ob(pb pbVar, CountDownLatch countDownLatch) {
        this.f79991d = countDownLatch;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f79991d.countDown();
    }
}
