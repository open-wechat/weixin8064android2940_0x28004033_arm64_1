package lp3;

import com.tencent.mm.modelbase.n1;
import wq4.iq5;
import wq4.jq5;

/* loaded from: classes2.dex */
public class g0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final boolean f299101d;

    /* renamed from: e, reason: collision with root package name */
    public final String f299102e;

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f299103f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f299104g = null;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f299105h = null;

    public g0(boolean z16, String str) {
        this.f299101d = z16;
        this.f299102e = str;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new iq5();
        lVar.f66575b = new jq5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/settranslationlanguageoplog";
        lVar.f66577d = 8222;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f299103f = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f299104g = u0Var;
        com.tencent.mm.modelbase.o oVar = this.f299103f;
        iq5 iq5Var = (iq5) oVar.f66620a.f66594a;
        iq5Var.f401812d = !this.f299101d;
        iq5Var.f401813e = this.f299102e;
        return dispatch(sVar, oVar, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 8222;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        this.f299104g.onSceneEnd(i17, i18, str, this);
        com.tencent.mm.modelbase.u0 u0Var = this.f299105h;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
