package com.tencent.liteav.base.util;

import java.util.concurrent.CountDownLatch;

/* loaded from: classes13.dex */
final /* synthetic */ class n implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final Runnable f27988a;

    /* renamed from: b, reason: collision with root package name */
    private final CountDownLatch f27989b;

    private n(Runnable runnable, CountDownLatch countDownLatch) {
        this.f27988a = runnable;
        this.f27989b = countDownLatch;
    }

    public static Runnable a(Runnable runnable, CountDownLatch countDownLatch) {
        return new n(runnable, countDownLatch);
    }

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable = this.f27988a;
        CountDownLatch countDownLatch = this.f27989b;
        runnable.run();
        countDownLatch.countDown();
    }
}
