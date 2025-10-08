package com.tencent.mm.modelbase;

import android.os.Looper;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes8.dex */
public abstract class o3 {
    public static f a(i iVar) {
        if (iVar == null) {
            throw new IllegalArgumentException("Cant use NULL cgi instance");
        }
        i3 i3Var = c3.f66498b;
        s1 s1Var = i3Var == null ? null : ((rg0.n) i3Var).f345564a.f345592b;
        if (s1Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SynchronousCgiCall", "NetSceneQueue not ready, just return NULL", null);
            return null;
        }
        if (x3.e()) {
            throw new IllegalAccessError("Cant call this function in main thread");
        }
        if (s1Var.f66670e.a().getThread().getId() == Thread.currentThread().getId()) {
            throw new IllegalAccessError("Cant call this function in NetSceneQueue's worker thread!!!");
        }
        AtomicReference atomicReference = new AtomicReference();
        CountDownLatch countDownLatch = new CountDownLatch(1);
        iVar.j().s(new m3(atomicReference, countDownLatch));
        try {
            countDownLatch.await();
            return (f) atomicReference.get();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SynchronousCgiCall", e16, "semaphore await exp ", new Object[0]);
            return null;
        }
    }

    public static f b(o oVar, long j16) {
        if (oVar == null) {
            throw new IllegalArgumentException("Cant use NULL rr");
        }
        i3 i3Var = c3.f66498b;
        s1 s1Var = i3Var == null ? null : ((rg0.n) i3Var).f345564a.f345592b;
        if (s1Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SynchronousCgiCall", "NetSceneQueue not ready, just return NULL", null);
            return null;
        }
        if (x3.e()) {
            throw new IllegalAccessError("Cant call this function in main thread");
        }
        if (s1Var.f66670e.a().getThread().getId() == Thread.currentThread().getId()) {
            throw new IllegalAccessError("Cant call this function in NetSceneQueue's worker thread!!!");
        }
        AtomicReference atomicReference = new AtomicReference();
        CountDownLatch countDownLatch = new CountDownLatch(1);
        c3.d(oVar, new k3(atomicReference, countDownLatch), false);
        new e4(Looper.getMainLooper(), (d4) new l3(atomicReference, countDownLatch), false).c(j16, j16);
        try {
            countDownLatch.await();
            return (f) atomicReference.get();
        } catch (InterruptedException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SynchronousCgiCall", e16, "latch await exp ", new Object[0]);
            return null;
        }
    }
}
