package mh4;

import wq4.de5;
import wq4.ee5;

/* loaded from: classes9.dex */
public class u1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f305304d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f305305e;

    /* renamed from: f */
    public final int f305306f;

    /* renamed from: g */
    public final String f305307g;

    public u1(de5 de5Var) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 1134;
        lVar.f66576c = "/cgi-bin/mmsearch-bin/searchreport";
        lVar.f66574a = de5Var;
        lVar.f66575b = new ee5();
        this.f305305e = lVar.a();
        this.f305306f = de5Var.f397312d;
        this.f305307g = de5Var.f397325t;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        int i16 = this.f305306f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.NetSceneWebSearchReport", "doScene %d", Integer.valueOf(i16));
        e3.e(5);
        e3.g(i16, 4, 0, 0, this.f305307g);
        this.f305304d = u0Var;
        return dispatch(sVar, this.f305305e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1134;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.NetSceneWebSearchReport", "netId %d | errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 != 0 || i18 != 0) {
            this.f305304d.onSceneEnd(i17, i18, str, this);
            e3.e(7);
        } else {
            this.f305304d.onSceneEnd(i17, i18, str, this);
            e3.e(6);
            e3.g(this.f305306f, 5, i17, i18, this.f305307g);
        }
    }
}
