package com.tencent.mm.plugin.exdevice.model;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import wq4.pg;
import wq4.qg;
import wq4.tl3;
import wq4.ul3;

/* loaded from: classes10.dex */
public class e2 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f93337d = null;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f93338e;

    public e2(String str, int i16) {
        this.f93338e = null;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new pg();
        lVar.f66575b = new qg();
        lVar.f66576c = "/cgi-bin/micromsg-bin/bindharddevice";
        lVar.f66577d = 536;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f93338e = oVarA;
        pg pgVar = (pg) oVarA.f66620a.f66594a;
        pgVar.f407350d = str == null ? "" : str;
        pgVar.f407351e = x8.q1(Integer.valueOf(i16));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f93337d = u0Var;
        return dispatch(sVar, this.f93338e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 536;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.protobuf.f fVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.NetSceneBindHardDevice", "onGYNetEnd netId = " + i16 + " errType = " + i17 + " errCode = " + i18 + str, null);
        if (i17 == 0 && i18 == 0) {
            com.tencent.mm.modelbase.o oVar = this.f93338e;
            qg qgVar = (oVar == null || (fVar = oVar.f66621b.f66604a) == null) ? null : (qg) fVar;
            tl3 tl3Var = qgVar.f408249d;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.NetSceneBindHardDevice", "hardDevice : DeviceIdServer = %s, DeviceType = %s", tl3Var.f410857e, tl3Var.f410856d);
            Object[] objArr = new Object[6];
            ul3 ul3Var = qgVar.f408250e;
            objArr[0] = ul3Var.f411716e;
            boolean zX0 = true;
            objArr[1] = ul3Var.f411715d;
            objArr[2] = ul3Var.f411717f;
            objArr[3] = ul3Var.f411718g;
            objArr[4] = Integer.valueOf(ul3Var.f411719h);
            objArr[5] = qgVar.f408251f == 0 ? "sync" : "async";
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.NetSceneBindHardDevice", "hardDeviceAttr : AuthKey = %s, BrandName = %s, Mac = %s, connProto = %s, ConnStrategy = %s, bindFlag = %s", objArr);
            if (l3.ya().m1(qgVar.f408250e.f411715d, qgVar.f408249d.f410857e) != null) {
                zX0 = l3.ya().x0(qgVar.f408249d.f410857e, qgVar.f408250e.f411715d);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.NetSceneBindHardDevice", "delete local deviceinfo : %s, ret : %b", qgVar.f408250e.f411715d, Boolean.valueOf(zX0));
            }
            zv1.b bVar = new zv1.b();
            q0.a(bVar, qgVar.f408249d, qgVar.f408250e);
            bVar.field_url = "";
            yv1.v vVarD = yv1.h1.a().d(bVar.field_mac);
            if (vVarD != null && vVarD.f439990e == 2) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.NetSceneBindHardDevice", "before do bind netscene, stop the channel now", null);
                l3.fa().b(bVar.field_mac);
                yv1.w wVarA = yv1.h1.a();
                long j16 = bVar.field_mac;
                HashMap map = wVarA.f439997a;
                if (map.containsKey(Long.valueOf(j16))) {
                    map.remove(Long.valueOf(j16));
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceInfoManager", "remove the device from map : %d", Long.valueOf(j16));
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceInfoManager", "device id not contains in the map : %d", Long.valueOf(j16));
                }
            }
            if (zX0) {
                l3.ya().insert(bVar);
            } else {
                l3.ya().v1(bVar);
            }
        }
        this.f93337d.onSceneEnd(i17, i18, str, this);
    }
}
