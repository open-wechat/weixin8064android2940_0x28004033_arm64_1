package com.tencent.mm.plugin.exdevice.model;

import wq4.kj5;
import wq4.lj5;

/* loaded from: classes4.dex */
public class m2 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f93448d = null;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f93449e;

    public m2(String str, String str2, String str3) {
        this.f93449e = null;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new kj5();
        lVar.f66575b = new lj5();
        lVar.f66576c = "/cgi-bin/mmoc-bin/hardware/searchbleharddevice";
        lVar.f66577d = 1706;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f93449e = oVarA;
        kj5 kj5Var = (kj5) oVarA.f66620a.f66594a;
        kj5Var.f403186d = str;
        kj5Var.f403187e = str2 == null ? "" : str2;
        kj5Var.f403188f = str3 == null ? "" : str3;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f93448d = u0Var;
        return dispatch(sVar, this.f93449e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1706;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.NetSceneSearchBLEHardDevice", "onGYNetEnd netId = " + i16 + " errType = " + i17 + " errCode = " + i18 + str, null);
        this.f93448d.onSceneEnd(i17, i18, str, this);
    }
}
