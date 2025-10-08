package nf3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import wq4.g46;
import wq4.h46;
import wq4.ku5;

/* loaded from: classes2.dex */
public class r extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f310940d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f310941e;

    public r(ku5 ku5Var, String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new g46();
        lVar.f66575b = new h46();
        lVar.f66576c = "/cgi-bin/micromsg-bin/submitmallfreeorder";
        lVar.f66577d = com.tencent.mm.plugin.appbrand.jsapi.lab.d.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f310941e = oVarA;
        ((g46) oVarA.f66620a.f66594a).f399620d = ku5Var;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f310940d = u0Var;
        return dispatch(sVar, this.f310941e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return com.tencent.mm.plugin.appbrand.jsapi.lab.d.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        h46 h46Var = (h46) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        if (i17 == 0 && i18 == 0) {
            String str2 = h46Var.f400520d;
        }
        this.f310940d.onSceneEnd(i17, i18, str, this);
    }
}
