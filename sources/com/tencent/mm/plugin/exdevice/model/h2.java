package com.tencent.mm.plugin.exdevice.model;

import wq4.s23;
import wq4.t23;

/* loaded from: classes2.dex */
public class h2 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f93371d = null;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f93372e;

    public h2(int i16) {
        this.f93372e = null;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new s23();
        lVar.f66575b = new t23();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getboundharddevices";
        lVar.f66577d = 539;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f93372e = oVarA;
        ((s23) oVarA.f66620a.f66594a).f409539d = i16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f93371d = u0Var;
        return dispatch(sVar, this.f93372e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 539;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.NetSceneGetBoundHardDevices", "onGYNetEnd netId = " + i16 + " errType = " + i17 + " errCode = " + i18 + str, null);
        this.f93371d.onSceneEnd(i17, i18, str, this);
    }
}
