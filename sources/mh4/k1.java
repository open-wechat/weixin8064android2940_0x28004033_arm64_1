package mh4;

import wq4.mt5;
import wq4.nt5;

/* loaded from: classes9.dex */
public class k1 extends a implements com.tencent.mm.network.l0 {

    /* renamed from: i */
    public final com.tencent.mm.modelbase.o f305187i;

    /* renamed from: m */
    public com.tencent.mm.modelbase.u0 f305188m;

    /* renamed from: n */
    public int f305189n = -1;

    /* renamed from: o */
    public nt5 f305190o;

    public k1(String str, int i16, String str2, String str3, int i17, String str4, int i18, String str5, String str6) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new mt5();
        lVar.f66575b = new nt5();
        lVar.f66576c = "/cgi-bin/mmsearch-bin/searchsimilaremoticon";
        lVar.f66577d = 2999;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f305187i = oVarA;
        mt5 mt5Var = (mt5) oVarA.f66620a.f66594a;
        mt5Var.f405147d = str;
        mt5Var.f405148e = i16;
        mt5Var.f405150g = str2;
        mt5Var.f405151h = str3;
        mt5Var.f405154n = i17;
        mt5Var.f405155o = str4;
        mt5Var.f405152i = com.tencent.mm.plugin.websearch.o1.a(0);
        mt5Var.f405149f = i18;
        mt5Var.f405153m = l2.i();
        mt5Var.f405158r = str6;
        mt5Var.f405157q = str5;
        mt5Var.f405159s = l2.g();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.NetSceneQuerySimilarEmotion", "Md5 %s Offset %d SearchId %s SessionId %s Tab %s RequestId %s Scene %d", str, Integer.valueOf(i16), str2, str3, Integer.valueOf(i17), str4, Integer.valueOf(i18));
    }

    @Override // mh4.a
    public String K() {
        return null;
    }

    @Override // mh4.a
    public int L() {
        return 0;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f305188m = u0Var;
        return dispatch(sVar, this.f305187i, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2999;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.NetSceneQuerySimilarEmotion", "netId %d errType %d errCode %d %s errMsg", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        this.f305190o = (nt5) this.f305187i.f66621b.f66604a;
        this.f305188m.onSceneEnd(i17, i18, str, this);
    }
}
