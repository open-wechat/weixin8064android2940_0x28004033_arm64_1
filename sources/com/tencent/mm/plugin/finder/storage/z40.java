package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes7.dex */
public final class z40 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ hd0 f120740d;

    public z40(hd0 hd0Var) {
        this.f120740d = hd0Var;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        rg0.j1.n().f345592b.s(3990, this);
        hd0 hd0Var = this.f120740d;
        if (hd0Var != null) {
            hd0Var.a(i16 == 0 && i17 == 0);
        }
    }
}
