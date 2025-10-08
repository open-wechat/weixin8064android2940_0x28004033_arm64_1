package wm4;

import com.tencent.maas.MJMaasVersion;
import wq4.av6;
import wq4.bv6;

/* loaded from: classes4.dex */
public final class c extends com.tencent.mm.modelbase.i {
    public c() {
        av6 av6Var = new av6();
        bv6 bv6Var = new bv6();
        if (qa5.i.f334114a == 0) {
            qa5.i.f334114a = 2014100;
        }
        av6Var.f395128d = qa5.i.f334114a;
        av6Var.f395133i = ((bo3.p) ((xm3.j) bv4.n0.c(xm3.j.class))).fa();
        ((fs0.g) bv4.n0.c(fs0.g.class)).getClass();
        av6Var.f395135n = MJMaasVersion.VERSION_NUMBER_INT_VALUE;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = av6Var;
        lVar.f66575b = bv6Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/wevisiongetmodel";
        lVar.f66577d = 10056;
        k(lVar.a());
    }
}
