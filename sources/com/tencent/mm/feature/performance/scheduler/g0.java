package com.tencent.mm.feature.performance.scheduler;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class g0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f63742d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f63743e;

    public g0(i0 i0Var, boolean z16) {
        this.f63742d = i0Var;
        this.f63743e = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i0 i0Var = this.f63742d;
        boolean z16 = this.f63743e;
        if (i0Var.f63752f || z16) {
            m2.j("MicroMsg.BgScheduler", "schedule task cancel " + i0Var.f63747a, null);
            Class cls = i0Var.f63750d;
            if (cls != null) {
                f0.f63739a.a(cls, true);
            }
        }
    }
}
