package com.tencent.mm.plugin.finder.live.widget;

/* loaded from: classes3.dex */
public final class a8 implements ba2.r1 {

    /* renamed from: d */
    public final /* synthetic */ d8 f111228d;

    public a8(d8 d8Var) {
        this.f111228d = d8Var;
    }

    @Override // ba2.r1
    public xd2.k W2() {
        d8 d8Var = this.f111228d;
        qb2.h4 h4Var = ((zd2.d4) d8Var.f111540c.P0(zd2.d4.class)).Y;
        if (h4Var != null) {
            return h4Var.e(((zd2.v0) d8Var.f111540c.P0(zd2.v0.class)).f444185n);
        }
        return null;
    }

    @Override // ba2.r1
    public xd2.k Y1() {
        d8 d8Var = this.f111228d;
        qb2.h4 h4Var = ((zd2.d4) d8Var.f111540c.P0(zd2.d4.class)).Y;
        if (h4Var == null) {
            return null;
        }
        xd2.p pVarV3 = ((zd2.d4) d8Var.f111540c.P0(zd2.d4.class)).V3();
        return h4Var.c(pVarV3 != null ? pVarV3.f422721c : null);
    }

    @Override // ba2.r1
    public qb2.h4 b2() {
        return ((zd2.d4) this.f111228d.f111540c.P0(zd2.d4.class)).Y;
    }
}
