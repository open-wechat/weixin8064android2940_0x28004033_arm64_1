package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class ny extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ cz f107656d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ny(cz czVar) {
        super(0);
        this.f107656d = czVar;
    }

    @Override // di5.a
    public Object invoke() {
        cz czVar = this.f107656d;
        String str = czVar.H;
        if (str == null) {
            str = "";
        }
        qb2.i4 i4Var = czVar.S;
        i4Var.getClass();
        i4Var.f334472f = str;
        i4Var.f334473g = true;
        qb2.dd ddVarV0 = czVar.V0();
        if (ddVarV0 != null) {
            ((qb2.e4) ddVarV0).e0(czVar.H, true, i4Var);
        }
        return oh5.f0.f319900a;
    }
}
