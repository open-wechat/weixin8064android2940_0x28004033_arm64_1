package com.tencent.mm.modelbase;

import com.tencent.mm.sdk.platformtools.d4;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes8.dex */
public class l3 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f66592d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f66593e;

    public l3(AtomicReference atomicReference, CountDownLatch countDownLatch) {
        this.f66592d = atomicReference;
        this.f66593e = countDownLatch;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        this.f66592d.set(new n3());
        this.f66593e.countDown();
        return false;
    }
}
