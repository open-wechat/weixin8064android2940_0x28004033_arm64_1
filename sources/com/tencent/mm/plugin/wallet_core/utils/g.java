package com.tencent.mm.plugin.wallet_core.utils;

/* loaded from: classes10.dex */
public class g implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e65.b f170859d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f170860e;

    public g(h hVar, e65.b bVar) {
        this.f170860e = hVar;
        this.f170859d = bVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        rg0.j1.i();
        rg0.j1.n().f345592b.s(1650, this);
        this.f170860e.f170866a.f170893d = null;
        e65.u.j(this.f170859d, new Object[0]);
    }
}
