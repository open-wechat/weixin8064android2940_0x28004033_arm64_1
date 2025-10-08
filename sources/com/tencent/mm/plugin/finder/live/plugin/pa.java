package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class pa extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sa f107809d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pa(sa saVar) {
        super(0);
        this.f107809d = saVar;
    }

    @Override // di5.a
    public Object invoke() {
        sa saVar = this.f107809d;
        com.tencent.mm.sdk.platformtools.m2.j(saVar.f108242p, "releaseBattle", null);
        ba2.s1 s1VarV1 = saVar.v1();
        if (s1VarV1 != null) {
            wa2.w wVar = (wa2.w) s1VarV1;
            wVar.e(null);
            ba2.s1.a(wVar, null, 1, null);
            wVar.g(8);
        }
        saVar.f108243q.h();
        saVar.K0(8);
        ((zd2.d4) saVar.P0(zd2.d4.class)).Y = null;
        y62.cw cwVar = (y62.cw) saVar.T0(y62.cw.class);
        if (cwVar != null && !cwVar.f430419u) {
            cwVar.P3(null);
        }
        ka2.w wVar2 = (ka2.w) saVar.W0(ka2.w.class);
        if (wVar2 != null) {
            wVar2.B1();
        }
        l72.n nVar = (l72.n) saVar.T0(l72.n.class);
        if (nVar != null) {
            nVar.N3(false);
        }
        return oh5.f0.f319900a;
    }
}
