package com.tencent.mm.plugin.finder.viewmodel.component;

import wq4.xc2;

/* loaded from: classes2.dex */
public final class ms implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ sf2.j5 f127122d;

    /* renamed from: e */
    public final /* synthetic */ bu f127123e;

    /* renamed from: f */
    public final /* synthetic */ c75.s0 f127124f;

    public ms(sf2.j5 j5Var, bu buVar, c75.s0 s0Var) {
        this.f127122d = j5Var;
        this.f127123e = buVar;
        this.f127124f = s0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        xc2 xc2Var = (xc2) obj;
        if (xc2Var == null) {
            return;
        }
        ji2.q qVarA = ji2.q.f280231h.a();
        sf2.j5 j5Var = this.f127122d;
        qVarA.c(xc2Var, true, j5Var.getItemId());
        bu buVar = this.f127123e;
        if (buVar.f125898o == j5Var.getItemId()) {
            c75.s0 s0Var = this.f127124f;
            buVar.j4(s0Var, new zt(buVar, s0Var, 1, true));
        }
    }
}
