package g32;

import java.util.Iterator;
import java.util.List;
import wq4.al2;
import wq4.cl4;
import wq4.kd;
import wq4.oh5;
import wq4.px0;
import wq4.qx0;
import wq4.rq0;

/* loaded from: classes.dex */
public final class d0 extends qp2.j {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(long j16, String objectNonceId, int i16, int i17, al2 al2Var, Boolean bool, List list) {
        super(al2Var, null, 2, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(objectNonceId, "objectNonceId");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        px0 px0Var = new px0();
        px0Var.set(1, Long.valueOf(j16));
        px0Var.set(4, objectNonceId);
        px0Var.set(2, Integer.valueOf(i16));
        px0Var.set(3, Integer.valueOf(i17));
        px0Var.set(5, i4.f235504a.b(3912, al2Var));
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                px0Var.getList(9).add((cl4) it.next());
            }
        }
        if (kotlin.jvm.internal.o.b(bool, Boolean.TRUE)) {
            px0Var.set(7, 2);
        }
        int integer = al2Var != null ? al2Var.getInteger(5) : 0;
        px0Var.set(6, ((fk2.f3) bv4.n0.c(fk2.f3.class)).Md(j16, integer));
        i4.f235504a.h((rq0) px0Var.getCustom(5), ph5.b0.c(new oh5.l(Integer.valueOf(integer), Long.valueOf(j16))), null);
        lVar.f66574a = px0Var;
        qx0 qx0Var = new qx0();
        qx0Var.set(0, new kd());
        kd kdVar = (kd) qx0Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = qx0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderfeedback";
        lVar.f66577d = 3912;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("CgiFinderFeedBack", "[CgiFinderFeedBack] feedId=" + j16 + " feedbackType=" + i16 + " subType=" + i17, null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        qx0 resp = (qx0) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
    }
}
