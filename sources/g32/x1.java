package g32;

import wq4.al2;
import wq4.g92;
import wq4.h92;
import wq4.kd;
import wq4.oh5;

/* loaded from: classes2.dex */
public final class x1 extends qp2.j {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(String query, String requestId, com.tencent.mm.protobuf.g gVar, int i16, al2 al2Var) {
        super(al2Var, null, 2, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(query, "query");
        kotlin.jvm.internal.o.g(requestId, "requestId");
        g92 g92Var = new g92();
        g92Var.set(1, i4.f235504a.a(11576));
        g92Var.set(2, query);
        g92Var.set(3, gVar);
        g92Var.set(5, Integer.valueOf(i16));
        g92Var.set(4, requestId);
        h92 h92Var = new h92();
        h92Var.set(0, new kd());
        kd kdVar = (kd) h92Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = g92Var;
        lVar.f66575b = h92Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findermixsearch";
        lVar.f66577d = 11576;
        k(lVar.a());
    }
}
