package com.tencent.mm.plugin.exdevice.model;

import wq4.nh5;
import wq4.tl3;
import wq4.vl3;
import wq4.wl3;

/* loaded from: classes10.dex */
public class k2 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f93414d = null;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f93415e;

    /* renamed from: f */
    public final String f93416f;

    /* renamed from: g */
    public final String f93417g;

    public k2(String str, String str2, String str3, int i16, byte[] bArr) {
        this.f93415e = null;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new vl3();
        lVar.f66575b = new wl3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/harddeviceauth";
        lVar.f66577d = 541;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f93415e = oVarA;
        vl3 vl3Var = (vl3) oVarA.f66620a.f66594a;
        tl3 tl3Var = new tl3();
        tl3Var.f410856d = str2;
        tl3Var.f410857e = str3;
        vl3Var.f412612d = tl3Var;
        vl3Var.f412613e = i16;
        nh5 nh5Var = new nh5();
        nh5Var.d(bArr);
        vl3Var.f412614f = nh5Var;
        this.f93416f = str3;
        this.f93417g = str;
    }

    public byte[] K() {
        try {
            return ((wl3) this.f93415e.f66621b.f66604a).f413525f.f405660f.f181696a;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.exdevice.NetSceneHardDeviceAuth", e16, "", new Object[0]);
            return null;
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f93414d = u0Var;
        return dispatch(sVar, this.f93415e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 541;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        byte[] bArr2;
        byte[] bArr3;
        byte[] bArr4;
        boolean z16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.NetSceneHardDeviceAuth", "onGYNetEnd netId = " + i16 + " errType = " + i17 + " errCode = " + i18 + str, null);
        zv1.b bVarD1 = l3.ya().d1(this.f93416f);
        String str2 = this.f93417g;
        if (i17 == 0 && i18 == 0) {
            com.tencent.mm.modelbase.o oVar = this.f93415e;
            wl3 wl3Var = (wl3) oVar.f66621b.f66604a;
            if (bVarD1 != null) {
                byte[] bArrK = K();
                if (bArrK != null) {
                    bVarD1.field_authBuf = bArrK;
                }
                bVarD1.f248195v = wl3Var.f413527h;
                bVarD1.f248194u = wl3Var.f413526g;
                bVarD1.f248193t = true;
                com.tencent.mm.modelbase.n nVar = oVar.f66621b;
                try {
                    bArr2 = ((wl3) nVar.f66604a).f413523d.f405660f.f181696a;
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.exdevice.NetSceneHardDeviceAuth", e16, "", new Object[0]);
                    bArr2 = null;
                }
                if (bArr2 != null) {
                    bArr3 = bArrK;
                    yv1.h1.a().h(bVarD1.field_mac, bArr2, 2);
                    if (yv1.h1.c().f93461a != null) {
                        ((yv1.k1) yv1.h1.c().f93461a).c(bVarD1.field_mac, bArr2);
                    }
                    bVarD1.field_sessionKey = bArr2;
                } else {
                    bArr3 = bArrK;
                }
                try {
                    bArr4 = ((wl3) nVar.f66604a).f413524e.f405660f.f181696a;
                } catch (Exception e17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.exdevice.NetSceneHardDeviceAuth", e17, "", new Object[0]);
                    bArr4 = null;
                }
                if (bArr4 != null) {
                    yv1.h1.a().h(bVarD1.field_mac, bArr4, 3);
                    bVarD1.field_sessionBuf = bArr4;
                }
                byte[] bArrK2 = K();
                if (bArr3 != null) {
                    z16 = true;
                    yv1.h1.a().h(bVarD1.field_mac, bArrK2, 1);
                    bVarD1.field_authBuf = bArr3;
                } else {
                    z16 = true;
                }
                bVarD1.f248196w = System.currentTimeMillis() / 1000;
                bVarD1.f248193t = z16;
                if (2 == yv1.h1.a().c(bVarD1.field_mac)) {
                    l3.ga();
                    o0.n(str2, bVarD1.field_url, 2, bVarD1.field_deviceID);
                }
                yv1.h1.a().i(bVarD1.field_mac);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.NetSceneHardDeviceAuth", "update local device auth infos = %b", Boolean.valueOf(l3.ya().update(bVarD1, new String[0])));
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.NetSceneHardDeviceAuth", "SubCoreExDevice.getHardDeviceInfoStorage().getByDeviceIdServer == null", null);
            }
        } else {
            if (bVarD1 != null) {
                yv1.h1.a().a(bVarD1.field_mac);
                l3.ga();
                o0.n(str2, bVarD1.field_url, 4, bVarD1.field_deviceID);
            }
            l3.ga().m(str2, 3);
        }
        this.f93414d.onSceneEnd(i17, i18, str, this);
    }
}
