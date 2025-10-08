package com.tencent.mm.plugin.exdevice.model;

import wq4.se3;
import wq4.te3;

/* loaded from: classes2.dex */
public class i2 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f93375d = null;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.o f93376e = null;

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f93375d = u0Var;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new se3();
        lVar.f66575b = new te3();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/rank/getsportdevicelist";
        lVar.f66577d = com.tencent.mm.plugin.appbrand.jsapi.pay.g1.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f93376e = oVarA;
        return dispatch(sVar, oVarA, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return com.tencent.mm.plugin.appbrand.jsapi.pay.g1.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.NetSceneGetSportDeviceList", "onGYNetEnd netId = " + i16 + " errType = " + i17 + " errCode = " + i18 + str, null);
        this.f93375d.onSceneEnd(i17, i18, str, this);
    }
}
