package p62;

import java.util.Map;

/* loaded from: classes3.dex */
public final class h3 implements tq1.a {

    /* renamed from: a */
    public final /* synthetic */ j3 f324803a;

    public h3(j3 j3Var) {
        this.f324803a = j3Var;
    }

    @Override // tq1.a
    public final Map b(String str) {
        t3 t3Var = this.f324803a.f324849f;
        if (t3Var == null) {
            return null;
        }
        String strE = ((z3) t3Var).e();
        if (strE == null) {
            strE = "";
        }
        int i16 = 1;
        oh5.l[] lVarArr = new oh5.l[1];
        if (kotlin.jvm.internal.o.b(strE, "")) {
            yc2.k4 k4Var = yc2.k4.f434067e;
        } else {
            yc2.k4 k4Var2 = yc2.k4.f434067e;
            i16 = 2;
        }
        lVarArr[0] = new oh5.l("cur_red_packet_source", Integer.valueOf(i16));
        return ph5.c1.k(lVarArr);
    }
}
