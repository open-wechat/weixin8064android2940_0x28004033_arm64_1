package mh4;

import com.tencent.mm.ui.oj;
import wq4.nt4;
import wq4.ot4;

/* loaded from: classes9.dex */
public class j1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f305180d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f305181e;

    /* renamed from: f */
    public final ot4 f305182f;

    public j1(nt4 nt4Var) {
        nt4Var.f406000n = oj.C() ? 1 : 0;
        nt4Var.f405994e = l2.i();
        nt4Var.f406003q = l2.g();
        ot4 ot4Var = new ot4();
        this.f305182f = ot4Var;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 1076;
        lVar.f66576c = "/cgi-bin/mmsearch-bin/pardussearch";
        lVar.f66574a = nt4Var;
        lVar.f66575b = ot4Var;
        this.f305181e = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f305180d = u0Var;
        return dispatch(sVar, this.f305181e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1076;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.NetScenePardusSearch", "netId %d errType %d errCode %d errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        this.f305180d.onSceneEnd(i17, i18, str, this);
    }
}
