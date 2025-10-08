package com.tencent.mm.plugin.exdevice.model;

import wq4.qg3;
import wq4.rg3;

/* loaded from: classes2.dex */
public class j2 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f93397d = null;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f93398e;

    public j2() {
        this.f93398e = null;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new qg3();
        lVar.f66575b = new rg3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/get_user_bind_iot_device_info";
        lVar.f66577d = 6693;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f93398e = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f93397d = u0Var;
        return dispatch(sVar, this.f93398e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 6693;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.NetSceneGetUserBindIotDeviceInfo", "onGYNetEnd netId = " + i16 + " errType = " + i17 + " errCode = " + i18 + str, null);
        this.f93397d.onSceneEnd(i17, i18, str, this);
    }
}
