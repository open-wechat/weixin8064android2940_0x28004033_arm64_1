package g32;

import java.util.LinkedList;
import wq4.al2;
import wq4.cd2;
import wq4.fp0;
import wq4.gp0;
import wq4.kd;
import wq4.rq0;
import wq4.zc2;

/* loaded from: classes2.dex */
public final class m extends qp2.j {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(long j16, int i16, String reportData, String reportBypassData, zc2 zc2Var, al2 al2Var) {
        LinkedList list;
        cd2 cd2Var;
        String string;
        super(al2Var, null, 2, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(reportData, "reportData");
        kotlin.jvm.internal.o.g(reportBypassData, "reportBypassData");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderadreport";
        lVar.f66577d = 9935;
        fp0 fp0Var = new fp0();
        i4 i4Var = i4.f235504a;
        fp0Var.set(1, i4Var.b(9935, al2Var));
        fp0Var.set(2, Integer.valueOf(i16));
        fp0Var.set(3, reportData);
        fp0Var.set(4, reportBypassData);
        fp0Var.set(5, zc2Var);
        i4Var.h((rq0) fp0Var.getCustom(1), ph5.b0.c(new oh5.l(Integer.valueOf(al2Var != null ? al2Var.getInteger(5) : 0), Long.valueOf(j16))), null);
        lVar.f66574a = fp0Var;
        gp0 gp0Var = new gp0();
        gp0Var.set(0, new kd());
        lVar.f66575b = gp0Var;
        k(lVar.a());
        StringBuilder sb6 = new StringBuilder("CgiFinderAdReport ");
        sb6.append(i16);
        sb6.append(", ");
        sb6.append(reportData);
        sb6.append(", sessionBuffer: ");
        rq0 rq0Var = (rq0) fp0Var.getCustom(1);
        sb6.append((rq0Var == null || (list = rq0Var.getList(7)) == null || (cd2Var = (cd2) ph5.n0.X(list)) == null || (string = cd2Var.getString(1)) == null) ? "" : string);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderAdReport", sb6.toString(), null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        gp0 resp = (gp0) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderAdReport", "CgiFinderAdReport onCgiEnd errType:" + i16 + ", errCode:" + i17 + ", errMsg:" + str + ' ', null);
    }
}
