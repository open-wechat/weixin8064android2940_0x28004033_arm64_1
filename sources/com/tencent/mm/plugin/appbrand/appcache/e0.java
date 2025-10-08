package com.tencent.mm.plugin.appbrand.appcache;

import com.tencent.mm.plugin.appbrand.ub;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public final class e0 implements ub {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f71123a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f71124b;

    public e0(AtomicBoolean atomicBoolean, CountDownLatch countDownLatch) {
        this.f71123a = atomicBoolean;
        this.f71124b = countDownLatch;
    }

    @Override // com.tencent.mm.plugin.appbrand.ub
    public void onSuccess() {
        this.f71123a.set(true);
        this.f71124b.countDown();
    }
}
