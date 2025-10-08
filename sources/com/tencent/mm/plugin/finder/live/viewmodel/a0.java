package com.tencent.mm.plugin.finder.live.viewmodel;

import wq4.zw2;

/* loaded from: classes3.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f110458d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f110459e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(a1 a1Var, String str) {
        super(0);
        this.f110458d = a1Var;
        this.f110459e = str;
    }

    @Override // di5.a
    public Object invoke() {
        ((cs.q0) ((ds.q0) bv4.n0.c(ds.q0.class))).getClass();
        com.tencent.mm.pluginsdk.model.app.d1 d1VarYa = qd3.p.ya();
        a1 a1Var = this.f110458d;
        zw2 zw2Var = a1Var.f110476w;
        d1VarYa.d(zw2Var != null ? zw2Var.getString(0) : null);
        ah0.v.V(new z(a1Var, this.f110459e));
        return oh5.f0.f319900a;
    }
}
