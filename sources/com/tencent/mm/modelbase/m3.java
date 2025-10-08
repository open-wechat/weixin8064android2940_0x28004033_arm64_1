package com.tencent.mm.modelbase;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes6.dex */
public class m3 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f66602a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f66603b;

    public m3(AtomicReference atomicReference, CountDownLatch countDownLatch) {
        this.f66602a = atomicReference;
        this.f66603b = countDownLatch;
    }

    @Override // a65.a
    public Object call(Object obj) {
        this.f66602a.set((f) obj);
        this.f66603b.countDown();
        return null;
    }
}
