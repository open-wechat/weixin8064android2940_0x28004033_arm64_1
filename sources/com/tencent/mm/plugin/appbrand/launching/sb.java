package com.tencent.mm.plugin.appbrand.launching;

import wq4.u20;

/* loaded from: classes8.dex */
public class sb implements h21.j4 {

    /* renamed from: a */
    public final /* synthetic */ ub f80308a;

    public sb(ub ubVar) {
        this.f80308a = ubVar;
    }

    @Override // h21.j4
    public u20 a() {
        u20 u20Var = new u20();
        rb rbVar = this.f80308a.f80368d;
        u20Var.f411237d = rbVar.f80256s;
        if (rbVar.K) {
            u20Var.f411239f = 1;
        } else {
            u20Var.f411239f = 101;
        }
        rbVar.f80260w.a(u20Var);
        return u20Var;
    }

    @Override // h21.j4
    public int b() {
        return 0;
    }

    @Override // h21.j4
    public String c() {
        return this.f80308a.f80368d.D;
    }
}
