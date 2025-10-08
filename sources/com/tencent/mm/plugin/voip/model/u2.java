package com.tencent.mm.plugin.voip.model;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes13.dex */
public class u2 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e3 f166760d;

    public u2(e3 e3Var) {
        this.f166760d = e3Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        e3 e3Var = this.f166760d;
        g1 g1Var = e3Var.f166394a;
        v2protocal v2protocalVar = g1Var.f166478x;
        if (v2protocalVar.f166829p == 0 && g1Var.f166461g && !g1Var.f166462h && v2protocalVar.f166852w1) {
            v2protocalVar.Q1.f166663a = 12;
            g1Var.v(1, -9004, "", -1);
        }
        e3Var.f166419z.d();
        return false;
    }
}
