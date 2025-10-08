package p62;

import java.util.Map;

/* loaded from: classes3.dex */
public final class g0 implements tq1.a {

    /* renamed from: a */
    public final /* synthetic */ i0 f324761a;

    public g0(i0 i0Var) {
        this.f324761a = i0Var;
    }

    @Override // tq1.a
    public final Map b(String str) {
        t3 t3Var = this.f324761a.f324816i;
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
