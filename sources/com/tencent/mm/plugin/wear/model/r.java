package com.tencent.mm.plugin.wear.model;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class r implements s53.z {
    public r(u uVar) {
    }

    @Override // s53.z
    public void T0(s53.e0 e0Var, s53.d0 d0Var) {
        if (vs4.c.f385908d || d0Var == null) {
            return;
        }
        String str = d0Var.f351944a;
        if (!x8.K0(str) && d0Var.f351948e > 0 && g.fa() != null && str.equals(g.fa().f171414d.f229385a)) {
            g.ya().a(new q(this));
        }
    }
}
