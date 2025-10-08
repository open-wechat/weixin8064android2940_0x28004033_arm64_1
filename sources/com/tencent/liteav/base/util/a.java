package com.tencent.liteav.base.util;

import java.util.concurrent.CountDownLatch;

/* loaded from: classes13.dex */
final /* synthetic */ class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final Runnable f27958a;

    /* renamed from: b, reason: collision with root package name */
    private final CountDownLatch f27959b;

    private a(Runnable runnable, CountDownLatch countDownLatch) {
        this.f27958a = runnable;
        this.f27959b = countDownLatch;
    }

    public static Runnable a(Runnable runnable, CountDownLatch countDownLatch) {
        return new a(runnable, countDownLatch);
    }

    @Override // java.lang.Runnable
    public final void run() {
        CustomHandler.lambda$runAndWaitDone$0(this.f27958a, this.f27959b);
    }
}
