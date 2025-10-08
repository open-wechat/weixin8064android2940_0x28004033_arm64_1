package com.tencent.mm.modelsimple;

import wq4.m24;
import wq4.n24;

/* loaded from: classes2.dex */
public class r0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0, p90.f {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f67259d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f67260e;

    public r0(int i16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new m24();
        lVar.f66575b = new n24();
        lVar.f66576c = "/cgi-bin/micromsg-bin/logout";
        lVar.f66577d = 282;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f67260e = oVarA;
        ((m24) oVarA.f66620a.f66594a).f404614d = i16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f67259d = u0Var;
        return dispatch(sVar, this.f67260e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 282;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.modelbase.u0 u0Var = this.f67259d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
