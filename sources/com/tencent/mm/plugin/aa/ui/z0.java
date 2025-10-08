package com.tencent.mm.plugin.aa.ui;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class z0 implements tw4.a1 {

    /* renamed from: a */
    public final /* synthetic */ AARemittanceUI f68678a;

    public z0(AARemittanceUI aARemittanceUI) {
        this.f68678a = aARemittanceUI;
    }

    @Override // tw4.a1
    public boolean onFinish(CharSequence charSequence) {
        if (x8.K0(charSequence.toString())) {
            AARemittanceUI aARemittanceUI = this.f68678a;
            aARemittanceUI.f68288y = null;
            aARemittanceUI.b7();
        } else {
            this.f68678a.f68288y = charSequence.toString();
            this.f68678a.b7();
        }
        rd5.u0 u0Var = rd5.t0.f344539d;
        y0 y0Var = new y0(this);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(y0Var, 300L, false);
        return true;
    }
}
