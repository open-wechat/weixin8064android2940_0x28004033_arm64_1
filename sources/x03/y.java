package x03;

import com.tencent.mm.modelbase.n1;
import wq4.y43;
import wq4.z43;

/* loaded from: classes8.dex */
public class y extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f419308d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.o f419309e;

    /* renamed from: f */
    public String f419310f;

    /* renamed from: g */
    public String f419311g;

    /* renamed from: h */
    public String f419312h;

    public y(double d16, double d17) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new y43();
        lVar.f66575b = new z43();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getcurlocation";
        lVar.f66577d = 665;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f419309e = oVarA;
        y43 y43Var = (y43) oVarA.f66620a.f66594a;
        y43Var.f414891e = d16;
        y43Var.f414890d = d17;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f419308d = u0Var;
        return dispatch(sVar, this.f419309e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 665;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        if (i17 == 0 && i18 == 0) {
            z43 z43Var = (z43) this.f419309e.f66621b.f66604a;
            this.f419312h = z43Var.f415731f;
            this.f419310f = z43Var.f415729d;
            this.f419311g = z43Var.f415730e;
        }
        this.f419308d.onSceneEnd(i17, i18, str, this);
    }
}
