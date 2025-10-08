package mh4;

import wq4.de5;
import wq4.ee5;

/* loaded from: classes9.dex */
public class o1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f305245d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f305246e;

    /* renamed from: f, reason: collision with root package name */
    public final int f305247f;

    /* renamed from: g, reason: collision with root package name */
    public final String f305248g;

    public o1(de5 de5Var) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = com.tencent.mm.minigame.download.mmdownloader.g.CTRL_INDEX;
        lVar.f66576c = "/cgi-bin/mmsearch-bin/recsearchreport";
        lVar.f66574a = de5Var;
        lVar.f66575b = new ee5();
        this.f305246e = lVar.a();
        this.f305247f = de5Var.f397312d;
        this.f305248g = de5Var.f397325t;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        int i16 = this.f305247f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.NetSceneWebSearchReport", "doScene %d", Integer.valueOf(i16));
        e3.e(5);
        e3.g(i16, 4, 0, 0, this.f305248g);
        this.f305245d = u0Var;
        return dispatch(sVar, this.f305246e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return com.tencent.mm.minigame.download.mmdownloader.g.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.NetSceneWebSearchReport", "netId %d | errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 != 0 || i18 != 0) {
            this.f305245d.onSceneEnd(i17, i18, str, this);
            e3.e(7);
        } else {
            this.f305245d.onSceneEnd(i17, i18, str, this);
            e3.e(6);
            e3.g(this.f305247f, 5, i17, i18, this.f305248g);
        }
    }
}
