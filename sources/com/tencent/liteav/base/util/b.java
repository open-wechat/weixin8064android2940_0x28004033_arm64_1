package com.tencent.liteav.base.util;

import java.util.concurrent.CountDownLatch;

/* loaded from: classes13.dex */
final /* synthetic */ class b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final Runnable f27960a;

    /* renamed from: b, reason: collision with root package name */
    private final CountDownLatch f27961b;

    private b(Runnable runnable, CountDownLatch countDownLatch) {
        this.f27960a = runnable;
        this.f27961b = countDownLatch;
    }

    public static Runnable a(Runnable runnable, CountDownLatch countDownLatch) {
        return new b(runnable, countDownLatch);
    }

    @Override // java.lang.Runnable
    public final void run() {
        CustomHandler.lambda$runAndWaitDone$1(this.f27960a, this.f27961b);
    }
}
