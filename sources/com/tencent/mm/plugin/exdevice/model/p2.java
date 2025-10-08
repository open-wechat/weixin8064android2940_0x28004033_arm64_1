package com.tencent.mm.plugin.exdevice.model;

import wq4.mm5;
import wq4.nh5;
import wq4.nm5;
import wq4.tl3;
import wq4.xl3;

/* loaded from: classes8.dex */
public class p2 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f93497d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f93498e = null;

    /* renamed from: f */
    public final String f93499f;

    public p2(long j16, String str, String str2, long j17, long j18, byte[] bArr, int i16) {
        this.f93497d = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.NetSceneSendHardDeviceMsg", "NetSceneSendHardDeviceMsg deviceType = %s, deviceId = %s, sessionId = %d, createTime = %d, data length = %d, msgType = %d", str, str2, Long.valueOf(j17), Long.valueOf(j18), Integer.valueOf(bArr.length), Integer.valueOf(i16));
        this.f93499f = str2;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new mm5();
        lVar.f66575b = new nm5();
        lVar.f66577d = 538;
        lVar.f66576c = "/cgi-bin/micromsg-bin/sendharddevicemsg";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f93497d = oVarA;
        mm5 mm5Var = (mm5) oVarA.f66620a.f66594a;
        tl3 tl3Var = new tl3();
        tl3Var.f410856d = str;
        tl3Var.f410857e = str2;
        mm5Var.f405029d = tl3Var;
        xl3 xl3Var = new xl3();
        xl3Var.f414453d = j17;
        xl3Var.f414454e = (int) j18;
        nh5 nh5Var = new nh5();
        nh5Var.d(bArr);
        xl3Var.f414455f = nh5Var;
        xl3Var.f414456g = i16;
        mm5Var.f405030e = xl3Var;
        if (j16 != 0) {
            nh5 nh5Var2 = new nh5();
            nh5Var2.d(yv1.h1.a().b(j16, 2));
            mm5Var.f405031f = nh5Var2;
        } else {
            zv1.b bVarD1 = l3.ya().d1(str2);
            if (bVarD1 != null) {
                nh5 nh5Var3 = new nh5();
                nh5Var3.d(bVarD1.field_sessionBuf);
                mm5Var.f405031f = nh5Var3;
            }
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f93498e = u0Var;
        return dispatch(sVar, this.f93497d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 538;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.NetSceneSendHardDeviceMsg", "onGYNetEnd netId = " + i16 + " errType = " + i17 + " errCode = " + i18 + str, null);
        this.f93498e.onSceneEnd(i17, i18, str, this);
    }
}
