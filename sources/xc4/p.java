package xc4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import wq4.n56;
import wq4.o56;

/* loaded from: classes.dex */
public class p extends n1 implements l0 {

    /* renamed from: d */
    public u0 f422440d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f422441e;

    /* renamed from: f */
    public int f422442f;

    /* renamed from: g */
    public int f422443g;

    public p(int i16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new n56();
        lVar.f66575b = new o56();
        lVar.f66576c = "/cgi-bin/micromsg-bin/switchopvoiceprint";
        lVar.f66577d = 615;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f422441e = oVarA;
        ((n56) oVarA.f66620a.f66594a).f405407d = i16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f422440d = u0Var;
        return dispatch(sVar, this.f422441e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 615;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        o56 o56Var = (o56) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        if (i17 != 0 && i18 != 0) {
            this.f422440d.onSceneEnd(i17, i18, str, this);
            return;
        }
        this.f422442f = o56Var.f406320e;
        this.f422443g = o56Var.f406319d;
        this.f422440d.onSceneEnd(i17, i18, str, this);
    }
}
