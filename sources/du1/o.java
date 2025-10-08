package du1;

import bv4.n0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.storage.r4;
import wq4.c53;
import wq4.d53;

/* loaded from: classes10.dex */
public class o extends n1 implements l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f216120d;

    /* renamed from: e */
    public u0 f216121e;

    /* renamed from: f */
    public final String f216122f;

    public o(String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new c53();
        lVar.f66575b = new d53();
        lVar.f66576c = "/cgi-bin/micromsg-bin/mmgetdesignersimpleinfo";
        lVar.f66577d = 239;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f216120d = lVar.a();
        this.f216122f = str;
    }

    public d53 K() {
        com.tencent.mm.modelbase.o oVar = this.f216120d;
        if (oVar == null) {
            return null;
        }
        return (d53) oVar.f66621b.f66604a;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f216121e = u0Var;
        com.tencent.mm.modelbase.o oVar = this.f216120d;
        c53 c53Var = (c53) oVar.f66620a.f66594a;
        c53Var.f396163d = this.f216122f;
        c53Var.f396164e = 0;
        c53Var.f396165f = null;
        return dispatch(sVar, oVar, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 239;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        uu4.r rVar;
        if (i17 == 0 && i18 == 0) {
            r4 r4VarDa = ((gz.g) ((qt1.s) n0.c(qt1.s.class))).da();
            synchronized (r4VarDa.f183736a) {
                rVar = r4VarDa.f183745j;
            }
            d53 d53VarK = K();
            String str2 = this.f216122f;
            rVar.G0(str2, d53VarK);
            cu1.p.f206136a.e(K().f397131d, str2);
        }
        this.f216121e.onSceneEnd(i17, i18, str, this);
    }
}
