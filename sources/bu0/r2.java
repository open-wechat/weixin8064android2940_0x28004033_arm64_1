package bu0;

import nt0.kc;
import wq4.vc3;
import wq4.wc3;

/* loaded from: classes5.dex */
public class r2 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0, f2 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f17928d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f17929e;

    /* renamed from: f */
    public wc3 f17930f;

    /* renamed from: g */
    public final g2 f17931g;

    public r2(g2 g2Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetReceiptAssisPluginMenu", "NetSceneGetReceiptAssisPluginMenu begin", null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 1769;
        lVar.f66576c = "/cgi-bin/mmpay-bin/getreceiptassismenu";
        vc3 vc3Var = new vc3();
        vc3Var.f412403d = kc.c();
        lVar.f66574a = vc3Var;
        lVar.f66575b = new wc3();
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66588o = 2;
        this.f17928d = lVar.a();
        this.f17931g = g2Var;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f17929e = u0Var;
        return dispatch(sVar, this.f17928d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1769;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneGetReceiptAssisPluginMenu", "errType = %s errCode = %s errMsg = %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
            this.f17930f = (wc3) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        }
        com.tencent.mm.modelbase.u0 u0Var = this.f17929e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
        g2 g2Var = this.f17931g;
        if (g2Var != null) {
            g2Var.a(i17, i18, str, this);
        }
    }
}
