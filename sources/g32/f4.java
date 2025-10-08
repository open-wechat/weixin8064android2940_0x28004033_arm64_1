package g32;

import java.util.LinkedList;
import wq4.al2;
import wq4.kd;
import wq4.oh5;
import wq4.xl2;
import wq4.yl2;

/* loaded from: classes2.dex */
public final class f4 extends qp2.j {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f4(String query, int i16, String requestId, LinkedList tags, com.tencent.mm.protobuf.g gVar, al2 al2Var) {
        super(al2Var, null, 2, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(query, "query");
        kotlin.jvm.internal.o.g(requestId, "requestId");
        kotlin.jvm.internal.o.g(tags, "tags");
        xl2 xl2Var = new xl2();
        xl2Var.set(1, i4.f235504a.b(10834, al2Var));
        xl2Var.set(2, query);
        xl2Var.set(3, gVar);
        xl2Var.set(4, Integer.valueOf(i16));
        xl2Var.set(5, requestId);
        xl2Var.set(6, tags);
        yl2 yl2Var = new yl2();
        yl2Var.set(0, new kd());
        kd kdVar = (kd) yl2Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = xl2Var;
        lVar.f66575b = yl2Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findersearchinteraction";
        lVar.f66577d = 10834;
        k(lVar.a());
    }
}
