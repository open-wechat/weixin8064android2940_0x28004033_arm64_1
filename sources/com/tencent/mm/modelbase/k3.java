package com.tencent.mm.modelbase;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes4.dex */
public class k3 implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f66572d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f66573e;

    public k3(AtomicReference atomicReference, CountDownLatch countDownLatch) {
        this.f66572d = atomicReference;
        this.f66573e = countDownLatch;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, o oVar, n1 n1Var) {
        this.f66572d.set(f.a(i16, i17, str, oVar.f66621b.f66604a, n1Var, null));
        this.f66573e.countDown();
        return 0;
    }
}
