package com.tencent.mm.plugin.finder.live.viewmodel;

import wq4.k91;

/* loaded from: classes.dex */
public final class i9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ o9 f110700d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i9(o9 o9Var) {
        super(0);
        this.f110700d = o9Var;
    }

    @Override // di5.a
    public Object invoke() {
        o9 o9Var = this.f110700d;
        o9Var.E3();
        k91 k91Var = (k91) ph5.n0.X(o9Var.f110857r);
        if (k91Var != null) {
            o9Var.f110858s = k91Var.getInteger(2);
        }
        o9Var.D3(o9Var.f110858s);
        bv4.m mVarC = bv4.n0.c(pp2.f5.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.f5.Ne((pp2.f5) mVarC, "FinderLiveVisitorRoleUIC.MENU_ID_DELETE_ROLE", null, 2, null);
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).N.e(65536, 9);
        return oh5.f0.f319900a;
    }
}
