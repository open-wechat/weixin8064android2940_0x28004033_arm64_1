package g32;

import wq4.kd;
import wq4.oh5;
import wq4.on2;
import wq4.pn2;

/* loaded from: classes2.dex */
public final class n2 extends qp2.j {
    public n2(long j16, long j17) {
        super(null, null, 3, null);
        on2 on2Var = new on2();
        on2Var.set(1, i4.f235504a.b(8138, this.f338750n));
        on2Var.set(2, Long.valueOf(j16));
        on2Var.set(3, Long.valueOf(j17));
        pn2 pn2Var = new pn2();
        pn2Var.set(0, new kd());
        kd kdVar = (kd) pn2Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = on2Var;
        lVar.f66575b = pn2Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findershownpssurvey";
        lVar.f66577d = 8138;
        k(lVar.a());
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        pn2 resp = (pn2) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
    }
}
