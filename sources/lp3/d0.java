package lp3;

import com.tencent.mm.modelbase.n1;
import wq4.be4;
import wq4.ce4;
import wq4.pi6;

/* loaded from: classes2.dex */
public class d0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f299085d;

    /* renamed from: e */
    public final String f299086e;

    /* renamed from: f */
    public final String f299087f;

    /* renamed from: g */
    public final int f299088g;

    public d0(String str, String str2, int i16, int i17) {
        this.f299086e = str;
        this.f299087f = str2;
        this.f299088g = i16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f299085d = u0Var;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        be4 be4Var = new be4();
        be4Var.f395502d = this.f299086e;
        be4Var.f395503e = this.f299087f;
        be4Var.f395504f = this.f299088g;
        lVar.f66574a = be4Var;
        lVar.f66576c = "/cgi-bin/mmbiz-bin/moduserauth";
        lVar.f66575b = new ce4();
        lVar.f66577d = 1144;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        return dispatch(sVar, lVar.a(), this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1144;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        ce4 ce4Var = (ce4) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        com.tencent.mm.modelbase.u0 u0Var = this.f299085d;
        pi6 pi6Var = ce4Var.f396351d;
        u0Var.onSceneEnd(i17, pi6Var.f407393d, pi6Var.f407394e, this);
    }
}
