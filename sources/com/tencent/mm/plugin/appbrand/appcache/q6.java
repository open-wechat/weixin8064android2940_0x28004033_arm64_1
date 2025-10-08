package com.tencent.mm.plugin.appbrand.appcache;

import com.tencent.mm.plugin.appbrand.ub;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public final class q6 implements ub {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f71518a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f71519b;

    public q6(AtomicBoolean atomicBoolean, CountDownLatch countDownLatch) {
        this.f71518a = atomicBoolean;
        this.f71519b = countDownLatch;
    }

    @Override // com.tencent.mm.plugin.appbrand.ub
    public void onSuccess() {
        this.f71518a.set(true);
        this.f71519b.countDown();
    }
}
