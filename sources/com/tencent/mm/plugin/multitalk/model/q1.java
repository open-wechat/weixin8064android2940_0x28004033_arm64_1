package com.tencent.mm.plugin.multitalk.model;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes13.dex */
public class q1 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f141279d;

    public q1(v0 v0Var) {
        this.f141279d = v0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        v0 v0Var = this.f141279d;
        if (v0Var.F == null) {
            v0Var.G = 0L;
            v0Var.f141378x0.d();
            return false;
        }
        if (v0.u(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
            v0Var.G(v0Var.F);
            v0Var.F = null;
            v0Var.G = 0L;
            v0Var.f141378x0.d();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(500L, 7L, 1L, false);
            return false;
        }
        if (System.currentTimeMillis() - v0Var.G < 60000) {
            return true;
        }
        v0Var.F = null;
        v0Var.G = 0L;
        v0Var.f141378x0.d();
        return false;
    }
}
