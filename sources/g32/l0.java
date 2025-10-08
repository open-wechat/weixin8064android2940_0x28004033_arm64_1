package g32;

import java.util.LinkedList;
import wq4.al2;
import wq4.b01;
import wq4.c01;
import wq4.kd;
import wq4.nu0;
import wq4.oh5;

/* loaded from: classes2.dex */
public final class l0 extends qp2.j {
    public l0(com.tencent.mm.protobuf.g gVar, al2 al2Var) {
        super(null, null, 3, null);
        b01 b01Var = new b01();
        b01Var.set(1, i4.f235504a.b(7394, al2Var));
        b01Var.set(2, gVar);
        c01 c01Var = new c01();
        c01Var.set(0, new kd());
        kd kdVar = (kd) c01Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = b01Var;
        lVar.f66575b = c01Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetcourselist";
        lVar.f66577d = 7394;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderGetCollectionList", "init lastBuffer:" + gVar, null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        c01 resp = (c01) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderGetCollectionList", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread() + ' ', null);
        LinkedList<nu0> list = resp.getList(1);
        kotlin.jvm.internal.o.f(list, "getCourse_info(...)");
        for (nu0 nu0Var : list) {
            dl2.d0 d0Var = dl2.d0.f214826a;
            kotlin.jvm.internal.o.d(nu0Var);
            d0Var.c(d0Var.e(nu0Var));
        }
    }
}
