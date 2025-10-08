package ep1;

import wq4.bt;
import wq4.ct;

/* loaded from: classes2.dex */
public class p1 extends com.tencent.mm.wallet_core.model.d1 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f222824d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f222825e;

    /* renamed from: f */
    public ct f222826f;

    public p1() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new bt();
        lVar.f66575b = new ct();
        lVar.f66577d = 1256;
        lVar.f66576c = "/cgi-bin/mmpay-bin/f2fannounce";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f222824d = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f222825e = u0Var;
        return dispatch(sVar, this.f222824d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1256;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr, long j16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneF2fAnnouce", "errType: %d, errCode: %d, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        this.f222826f = (ct) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        com.tencent.mm.modelbase.u0 u0Var = this.f222825e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
