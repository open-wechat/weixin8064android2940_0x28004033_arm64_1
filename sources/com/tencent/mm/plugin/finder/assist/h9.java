package com.tencent.mm.plugin.finder.assist;

/* loaded from: classes.dex */
public final class h9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ i9 f96741d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h9(i9 i9Var) {
        super(0);
        this.f96741d = i9Var;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("end() dismiss loadingCount:");
        i9 i9Var = this.f96741d;
        sb6.append(i9Var.f96778e);
        com.tencent.mm.sdk.platformtools.m2.j("MultiDelayLoadingComponent", sb6.toString(), null);
        qp2.s sVar = i9Var.f338742b;
        if (sVar != null) {
            sVar.a();
        }
        return oh5.f0.f319900a;
    }
}
