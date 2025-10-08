package com.tencent.mm.plugin.exdevice.model;

import com.tencent.mm.feature.exdevice.NetworkDeviceInfo;
import wq4.nb6;
import wq4.ob6;
import wq4.s44;

/* loaded from: classes8.dex */
public class q2 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f93502d = null;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f93503e;

    /* renamed from: f */
    public final NetworkDeviceInfo f93504f;

    public q2(s44 s44Var, NetworkDeviceInfo networkDeviceInfo) {
        this.f93503e = null;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new nb6();
        lVar.f66575b = new ob6();
        lVar.f66576c = "/cgi-bin/mmiot-bin/mmiot/mmiot_transfermsgtodevice";
        lVar.f66577d = 6844;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f93503e = oVarA;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.NetSceneTransferToIotDevice", "deviceid %s", networkDeviceInfo.f62743d);
        nb6 nb6Var = (nb6) oVarA.f66620a.f66594a;
        nb6Var.f405565d = networkDeviceInfo.f62752p;
        nb6Var.f405566e = networkDeviceInfo.f62743d;
        nb6Var.f405567f = s44Var;
        this.f93504f = networkDeviceInfo;
    }

    public ob6 K() {
        com.tencent.mm.protobuf.f fVar;
        com.tencent.mm.modelbase.o oVar = this.f93503e;
        if (oVar == null || (fVar = oVar.f66621b.f66604a) == null) {
            return null;
        }
        return (ob6) fVar;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f93502d = u0Var;
        return dispatch(sVar, this.f93503e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 6844;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.NetSceneTransferToIotDevice", "onGYNetEnd netId = " + i16 + " errType = " + i17 + " errCode = " + i18 + str, null);
        this.f93502d.onSceneEnd(i17, i18, str, this);
    }
}
