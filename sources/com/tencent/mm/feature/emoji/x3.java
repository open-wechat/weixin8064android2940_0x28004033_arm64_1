package com.tencent.mm.feature.emoji;

import java.util.concurrent.CountDownLatch;

/* loaded from: classes4.dex */
public final class x3 implements yp.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f62715a;

    public x3(CountDownLatch countDownLatch) {
        this.f62715a = countDownLatch;
    }

    @Override // yp.p
    public void a(boolean z16) {
        this.f62715a.countDown();
    }
}
