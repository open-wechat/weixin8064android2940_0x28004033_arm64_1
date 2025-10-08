package g32;

import com.tencent.mm.plugin.finder.storage.nd0;
import java.util.LinkedList;
import wq4.ag2;
import wq4.al2;
import wq4.ew0;
import wq4.kd;
import wq4.nu0;
import wq4.oh5;
import wq4.v31;
import wq4.w31;

/* loaded from: classes2.dex */
public final class e1 extends qp2.j {
    public e1(com.tencent.mm.protobuf.g gVar, al2 al2Var) {
        super(null, null, 3, null);
        v31 v31Var = new v31();
        v31Var.set(1, i4.f235504a.b(14144, al2Var));
        v31Var.set(2, gVar);
        w31 w31Var = new w31();
        w31Var.set(0, new kd());
        kd kdVar = (kd) w31Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = v31Var;
        lVar.f66575b = w31Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetpaidcollectionlist";
        lVar.f66577d = 14144;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderGetCollectionList", "init lastBuffer:" + gVar, null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        w31 resp = (w31) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderGetCollectionList", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread() + ' ', null);
        LinkedList<ag2> list = resp.getList(1);
        kotlin.jvm.internal.o.f(list, "getCollection_info(...)");
        for (ag2 ag2Var : list) {
            nu0 nu0Var = (nu0) ag2Var.getCustom(0);
            if (nu0Var != null) {
                dl2.d0 d0Var = dl2.d0.f214826a;
                d0Var.c(d0Var.e(nu0Var));
            }
            ew0 ew0Var = (ew0) ag2Var.getCustom(1);
            if (ew0Var != null) {
                dl2.d0 d0Var2 = dl2.d0.f214826a;
                nd0 nd0Var = new nd0();
                nd0Var.field_topic_id = ew0Var.getLong(0);
                nd0Var.field_dramaInfo = ew0Var;
                nd0Var.field_courseInfo = new nu0();
                d0Var2.c(nd0Var);
            }
        }
    }
}
