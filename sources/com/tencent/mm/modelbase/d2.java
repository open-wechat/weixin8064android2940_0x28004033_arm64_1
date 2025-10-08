package com.tencent.mm.modelbase;

/* loaded from: classes13.dex */
public class d2 implements zq.o {

    /* renamed from: a */
    public final /* synthetic */ e2 f66508a;

    public d2(e2 e2Var) {
        this.f66508a = e2Var;
    }

    @Override // zq.o
    public boolean a(zq.n nVar) {
        j1 j1Var = (j1) nVar;
        if (j1Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneQueue", "%s returns null, skip notifying.", j1Var);
            return false;
        }
        e2 e2Var = this.f66508a;
        j1Var.onSceneEnd(e2Var.f66515e, e2Var.f66516f, e2Var.f66517g, e2Var.f66514d);
        return false;
    }
}
