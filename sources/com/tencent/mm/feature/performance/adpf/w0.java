package com.tencent.mm.feature.performance.adpf;

import android.os.CancellationSignal;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes11.dex */
public final class w0 extends jo3.a {

    /* renamed from: a, reason: collision with root package name */
    public final oh5.g f63555a = oh5.h.a(v0.f63552d);

    /* renamed from: b, reason: collision with root package name */
    public final oh5.g f63556b = oh5.h.a(new u0(this));

    @Override // jo3.a
    public void onTaskCanceled() {
        ReentrantLock reentrantLock = (ReentrantLock) ((oh5.n) this.f63555a).getValue();
        reentrantLock.lock();
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdpfIdleChargingLifecycleTask", "onTaskCanceled", null);
            ((s0) ((c70.f) bv4.n0.c(c70.f.class))).ma(IAdpfState.STATE_BG_SCHEDULE, false);
            ((Condition) ((oh5.n) this.f63556b).getValue()).signalAll();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // jo3.a
    public boolean onTaskExecute(CancellationSignal cancellationSignal) {
        kotlin.jvm.internal.o.g(cancellationSignal, "cancellationSignal");
        ReentrantLock reentrantLock = (ReentrantLock) ((oh5.n) this.f63555a).getValue();
        reentrantLock.lock();
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdpfIdleChargingLifecycleTask", "onTaskExecute", null);
            ((s0) ((c70.f) bv4.n0.c(c70.f.class))).ma(IAdpfState.STATE_BG_SCHEDULE, true);
            ((Condition) ((oh5.n) this.f63556b).getValue()).await();
            reentrantLock.unlock();
            return !cancellationSignal.isCanceled();
        } catch (Throwable th6) {
            reentrantLock.unlock();
            throw th6;
        }
    }
}
