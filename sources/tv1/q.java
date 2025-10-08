package tv1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import wq4.kf6;
import wq4.lf6;

/* loaded from: classes2.dex */
public class q extends n1 implements l0 {

    /* renamed from: d */
    public u0 f367209d = null;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f367210e;

    /* renamed from: f */
    public final int f367211f;

    /* renamed from: g */
    public int f367212g;

    public q(int i16, int i17) {
        this.f367210e = null;
        this.f367211f = i16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new kf6();
        lVar.f66575b = new lf6();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/rank/updateranksetting";
        lVar.f66577d = 1044;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f367210e = oVarA;
        kf6 kf6Var = (kf6) oVarA.f66620a.f66594a;
        kf6Var.f403087d = i16;
        kf6Var.f403088e = i17;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f367209d = u0Var;
        return dispatch(sVar, this.f367210e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1044;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        if (i17 == 0 && i18 == 0) {
            this.f367212g = ((lf6) this.f367210e.f66621b.f66604a).f404035d;
        }
        this.f367209d.onSceneEnd(i17, i18, str, this);
    }
}
