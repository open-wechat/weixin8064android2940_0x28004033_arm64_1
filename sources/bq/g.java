package bq;

import bv4.n0;
import dz0.w6;
import pp2.f5;
import wq4.ag3;
import wq4.bg3;
import wq4.vd6;

/* loaded from: classes9.dex */
public final class g extends com.tencent.mm.modelbase.i {
    public g(int i16, String finderUsername, com.tencent.mm.protobuf.g gVar) {
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        ag3 ag3Var = new ag3();
        bg3 bg3Var = new bg3();
        vd6 vd6Var = new vd6();
        vd6Var.f412428d = i16;
        vd6Var.f412429e = finderUsername;
        ag3Var.f394759d = vd6Var;
        ag3Var.f394760e = gVar;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = ag3Var;
        lVar.f66575b = bg3Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/getugcemojilist";
        lVar.f66577d = 10742;
        k(lVar.a());
    }

    @Override // com.tencent.mm.modelbase.i
    public ma5.g j() {
        ((w6) ((f5) n0.c(f5.class))).getClass();
        qp2.k.f338754a.a(10742);
        ma5.g gVarJ = super.j();
        kotlin.jvm.internal.o.f(gVarJ, "run(...)");
        return gVarJ;
    }
}
