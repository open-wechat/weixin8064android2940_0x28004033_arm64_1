package com.tencent.mm.plugin.exdevice.model;

import wq4.fl5;
import wq4.gl5;
import wq4.tl3;

/* loaded from: classes2.dex */
public class o2 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f93493d = null;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f93494e;

    public o2(String str, String str2, String str3) {
        this.f93494e = null;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new fl5();
        lVar.f66575b = new gl5();
        lVar.f66576c = "/cgi-bin/mmoc-bin/hardware/searchwifiharddevice";
        lVar.f66577d = 1270;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f93494e = oVarA;
        fl5 fl5Var = (fl5) oVarA.f66620a.f66594a;
        tl3 tl3Var = new tl3();
        fl5Var.f399153d = tl3Var;
        tl3Var.f410856d = str;
        tl3Var.f410857e = str2;
        fl5Var.f399154e = str3;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f93493d = u0Var;
        return dispatch(sVar, this.f93494e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1270;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.NetSceneSearchWiFiHardDevice", "onGYNetEnd netId = " + i16 + " errType = " + i17 + " errCode = " + i18 + str, null);
        this.f93493d.onSceneEnd(i17, i18, str, this);
    }
}
