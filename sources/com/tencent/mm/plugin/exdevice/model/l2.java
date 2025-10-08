package com.tencent.mm.plugin.exdevice.model;

import wq4.am3;
import wq4.bm3;
import wq4.kd;
import wq4.oh5;

/* loaded from: classes8.dex */
public class l2 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f93425d = null;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f93426e;

    /* renamed from: f */
    public final String f93427f;

    public l2(String str, String str2, String str3, int i16) {
        this.f93426e = null;
        this.f93427f = null;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new am3();
        lVar.f66575b = new bm3();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/device/subscribestatus";
        lVar.f66577d = com.tencent.mm.plugin.appbrand.jsapi.bluetooth.h0.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f93426e = oVarA;
        am3 am3Var = (am3) oVarA.f66620a.f66594a;
        am3Var.f394900d = com.tencent.mm.protobuf.g.c(str2);
        am3Var.f394901e = com.tencent.mm.protobuf.g.c(str3);
        am3Var.f394902f = i16;
        this.f93427f = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f93425d = u0Var;
        return dispatch(sVar, this.f93426e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return com.tencent.mm.plugin.appbrand.jsapi.bluetooth.h0.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.NetSceneHardDeviceStatusSubscribe", "onGYNetEnd netId = " + i16 + " errType = " + i17 + " errCode = " + i18 + str, null);
        l3.ya().d1(this.f93427f);
        if (i17 == 0 && i18 == 0) {
            kd baseResponse = ((bm3) this.f93426e.f66621b.f66604a).getBaseResponse();
            int i19 = baseResponse.f403044d;
            oh5 oh5Var = baseResponse.f403045e;
            if (oh5Var.f406578e) {
                oh5Var.getClass();
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.NetSceneHardDeviceStatusSubscribe", "HardDeviceStatusSubResponse: ret=" + i19 + ",msg=" + str, null);
        }
        this.f93425d.onSceneEnd(i17, i18, str, this);
    }
}
