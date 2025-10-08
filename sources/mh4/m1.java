package mh4;

import wq4.ax6;
import wq4.el5;
import wq4.sv3;

/* loaded from: classes8.dex */
public class m1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f305228d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f305229e;

    /* renamed from: f, reason: collision with root package name */
    public final long f305230f = System.currentTimeMillis();

    /* renamed from: g, reason: collision with root package name */
    public final String f305231g;

    /* renamed from: h, reason: collision with root package name */
    public final int f305232h;

    public m1(String str, String str2, int i16) {
        this.f305232h = i16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 2975;
        lVar.f66576c = "/cgi-bin/mmsearch-bin/searchwebquery";
        lVar.f66574a = new el5();
        lVar.f66575b = new ax6();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f305229e = oVarA;
        el5 el5Var = (el5) oVarA.f66620a.f66594a;
        el5Var.f398267d = str2;
        el5Var.f398268e = str;
        sv3 sv3VarI = l2.i();
        el5Var.f398270g = sv3VarI;
        this.f305231g = str;
        if (sv3VarI == null) {
            sv3 sv3Var = new sv3();
            el5Var.f398270g = sv3Var;
            sv3Var.f410229n = !l2.j() ? 1 : 0;
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f305228d = u0Var;
        return dispatch(sVar, this.f305229e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2975;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.NetSceneSearchWebQuery", "netId %d | errType %d | errCode %d | errMsg %s useTime %d", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str, Long.valueOf(System.currentTimeMillis() - this.f305230f));
        this.f305228d.onSceneEnd(i17, i18, str, this);
    }
}
