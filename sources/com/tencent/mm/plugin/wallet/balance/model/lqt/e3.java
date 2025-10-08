package com.tencent.mm.plugin.wallet.balance.model.lqt;

import wq4.tp4;
import wq4.up4;

/* loaded from: classes4.dex */
public class e3 extends com.tencent.mm.wallet_core.model.d1 {

    /* renamed from: d, reason: collision with root package name */
    public up4 f167603d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f167604e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f167605f;

    public e3(String str, String str2) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new tp4();
        lVar.f66575b = new up4();
        lVar.f66577d = 2996;
        lVar.f66576c = "/cgi-bin/mmpay-bin/openlqbaccount";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f167604e = oVarA;
        tp4 tp4Var = (tp4) oVarA.f66620a.f66594a;
        tp4Var.f410922d = str;
        tp4Var.f410923e = str2;
        tp4Var.f410924f = b3.f167597a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneOpenLqbAccount", "NetSceneOpenLqbAccount, eCardType: %s, extraData: %s", str, str2);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f167605f = u0Var;
        return dispatch(sVar, this.f167604e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2996;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr, long j16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneOpenLqbAccount", "onGYNetEnd, errType: %s, errCode: %s", Integer.valueOf(i17), Integer.valueOf(i18));
        up4 up4Var = (up4) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f167603d = up4Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneOpenLqbAccount", "onGYNetEnd, retcode: %s, retmsg: %s", Integer.valueOf(up4Var.f411841d), this.f167603d.f411842e);
        up4 up4Var2 = this.f167603d;
        if (up4Var2.f411841d == 0) {
            b3.c(up4Var2.f411844g);
        }
        com.tencent.mm.modelbase.u0 u0Var = this.f167605f;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
