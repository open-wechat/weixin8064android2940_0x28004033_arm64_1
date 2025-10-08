package com.tencent.mm.plugin.exdevice.model;

import wq4.lb6;
import wq4.mb6;
import wq4.s44;

/* loaded from: classes5.dex */
public class g2 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f93363d = null;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f93364e;

    /* renamed from: f */
    public final String f93365f;

    /* renamed from: g */
    public final int f93366g;

    public g2(s44 s44Var, String str, String str2, int i16) {
        this.f93364e = null;
        this.f93365f = null;
        this.f93366g = 0;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new lb6();
        lVar.f66575b = new mb6();
        lVar.f66576c = "/cgi-bin/mmoc-bin/hardware/transfermsgtodevice";
        lVar.f66577d = 1717;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f93364e = oVarA;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.NetSceneGetAppMsgInfo", "deviceid %s", str2);
        lb6 lb6Var = (lb6) oVarA.f66620a.f66594a;
        lb6Var.f403935e = str;
        lb6Var.f403934d = str2;
        lb6Var.f403936f = s44Var;
        lb6Var.f403937g = i16;
        this.f93365f = str2;
        this.f93366g = i16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f93363d = u0Var;
        return dispatch(sVar, this.f93364e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1717;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.NetSceneGetAppMsgInfo", "onGYNetEnd netId = " + i16 + " errType = " + i17 + " errCode = " + i18 + str, null);
        this.f93363d.onSceneEnd(i17, i18, str, this);
    }
}
