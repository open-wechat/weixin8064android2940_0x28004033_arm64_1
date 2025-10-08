package com.tencent.mm.plugin.exdevice.model;

import com.tencent.tavkit.component.TAVPlayer;
import wq4.fk5;
import wq4.gk5;

/* loaded from: classes2.dex */
public class n2 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f93455d = null;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f93456e;

    public n2(String str) {
        this.f93456e = null;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new fk5();
        lVar.f66575b = new gk5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/searchharddevice";
        lVar.f66577d = TAVPlayer.VIDEO_PLAYER_WIDTH;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f93456e = oVarA;
        ((fk5) oVarA.f66620a.f66594a).f399137d = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f93455d = u0Var;
        return dispatch(sVar, this.f93456e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return TAVPlayer.VIDEO_PLAYER_WIDTH;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.NetSceneSearchHardDevice", "onGYNetEnd netId = " + i16 + " errType = " + i17 + " errCode = " + i18 + str, null);
        this.f93455d.onSceneEnd(i17, i18, str, this);
    }
}
