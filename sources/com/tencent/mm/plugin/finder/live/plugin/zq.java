package com.tencent.mm.plugin.finder.live.plugin;

import wq4.xa1;

/* loaded from: classes3.dex */
public final class zq extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nr f109324d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xa1 f109325e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zq(nr nrVar, xa1 xa1Var) {
        super(0);
        this.f109324d = nrVar;
        this.f109325e = xa1Var;
    }

    @Override // di5.a
    public Object invoke() {
        y62.nl nlVar = (y62.nl) this.f109324d.T0(y62.nl.class);
        if (nlVar != null) {
            xa1 xa1Var = this.f109325e;
            String string = xa1Var.getString(2);
            kotlin.jvm.internal.o.d(string);
            nlVar.Y3(ph5.b0.c(new oh5.o(string, xa1Var.getString(2), "[\u56fe\u7247]")));
        }
        return oh5.f0.f319900a;
    }
}
