package mh4;

import wq4.vx6;
import wq4.wx6;

/* loaded from: classes9.dex */
public class n1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f305239d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f305240e;

    /* renamed from: f */
    public wx6 f305241f;

    /* renamed from: g */
    public final l1 f305242g;

    public n1(l1 l1Var) {
        this.f305242g = l1Var;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 4858;
        lVar.f66576c = "/cgi-bin/mmsearch-bin/mmtagsearch";
        lVar.f66574a = new vx6();
        lVar.f66575b = new wx6();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f305240e = oVarA;
        l1Var.a((vx6) oVarA.f66620a.f66594a, 6, l2.i(), l2.g());
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f305239d = u0Var;
        return dispatch(sVar, this.f305240e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4858;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        Object[] objArr = {Integer.valueOf(i17), Integer.valueOf(i18), str};
        int i19 = uk.b.f373543a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.NetSceneTagSearch", "onGYNetEnd errType:%s errCode:%s errMsg:%s", objArr);
        this.f305241f = (wx6) this.f305240e.f66621b.f66604a;
        com.tencent.mm.modelbase.u0 u0Var = this.f305239d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
