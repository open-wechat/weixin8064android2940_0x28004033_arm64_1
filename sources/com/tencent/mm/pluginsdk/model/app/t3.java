package com.tencent.mm.pluginsdk.model.app;

import wq4.p34;
import wq4.q34;

/* loaded from: classes4.dex */
public class t3 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f178854d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f178855e;

    public t3(int i16, int i17, String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new p34();
        lVar.f66575b = new q34();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/usrmsg/getserviceapplist";
        lVar.f66577d = w51.d.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f178855e = oVarA;
        p34 p34Var = (p34) oVarA.f66620a.f66594a;
        p34Var.f407027d = i16;
        p34Var.f407028e = i17;
        p34Var.f407029f = str;
        rg0.j1.i();
        p34Var.f407030g = ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_REGION_TYPE_INT_SYNC, 0)).intValue() + "";
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f178854d = u0Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetServiceAppList", "do scene", null);
        return dispatch(sVar, this.f178855e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return w51.d.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.modelbase.u0 u0Var = this.f178854d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
