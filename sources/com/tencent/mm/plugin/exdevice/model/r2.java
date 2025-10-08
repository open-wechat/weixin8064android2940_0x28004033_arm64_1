package com.tencent.mm.plugin.exdevice.model;

import wq4.fe6;
import wq4.ge6;
import wq4.tl3;

/* loaded from: classes10.dex */
public class r2 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f93510d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f93511e;

    /* renamed from: f */
    public final tl3 f93512f;

    public r2(tl3 tl3Var, int i16) {
        this.f93512f = tl3Var;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new fe6();
        lVar.f66575b = new ge6();
        lVar.f66577d = 537;
        lVar.f66576c = "/cgi-bin/micromsg-bin/unbindharddevice";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f93511e = oVarA;
        fe6 fe6Var = (fe6) oVarA.f66620a.f66594a;
        fe6Var.f399014d = tl3Var;
        fe6Var.f399015e = i16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f93510d = u0Var;
        return dispatch(sVar, this.f93511e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 537;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.protobuf.f fVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.NetSceneUnBindHardDevice", "onGYNetEnd netId = %d, errType= %d, errCode = %d , errMsg =%s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        a2.INSTANCE.i(0L);
        zv1.c cVarYa = l3.ya();
        tl3 tl3Var = this.f93512f;
        zv1.b bVarD1 = cVarYa.d1(tl3Var.f410857e);
        if (bVarD1 != null) {
            if (yv1.h1.c().f93461a != null) {
                if (!((yv1.k1) yv1.h1.c().f93461a).e(bVarD1.field_mac)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.NetSceneUnBindHardDevice", "stopChannel Failed!!!", null);
                }
            }
            if (!l3.ya().x0(tl3Var.f410857e, tl3Var.f410856d)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.NetSceneUnBindHardDevice", "deleteByDeviceId Failed!!!", null);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.NetSceneUnBindHardDevice", "getByDeviceIdServer Failed!!! DeviceIDServer = %s", tl3Var.f410857e);
        }
        if (i17 != 0 || i18 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.NetSceneUnBindHardDevice", "scene.getType() = %s", 537);
        }
        com.tencent.mm.modelbase.o oVar = this.f93511e;
        if (((oVar == null || (fVar = oVar.f66621b.f66604a) == null) ? null : (ge6) fVar) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.NetSceneUnBindHardDevice", "UnbindHardDevice resp or req is null", null);
        }
        this.f93510d.onSceneEnd(i17, i18, str, this);
    }
}
