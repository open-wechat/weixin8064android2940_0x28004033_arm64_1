package lo;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import nt0.b2;
import nt0.q7;
import r53.i3;
import rg0.j1;
import s53.h0;

/* loaded from: classes7.dex */
public abstract class b {
    public static void a(d3 d3Var) {
        nh5.a.g(null, d3Var != null);
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(d3Var.h1(), true);
        if (d3VarN != null && !x8.K0(d3VarN.h1())) {
            d3Var = d3VarN;
        }
        d3Var.H2();
        d(d3Var);
    }

    public static void b(d3 d3Var) {
        nh5.a.g(null, d3Var != null);
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(d3Var.h1(), true);
        if (d3VarN != null && !x8.K0(d3VarN.h1())) {
            d3Var = d3VarN;
        }
        d3Var.r3();
        d(d3Var);
    }

    public static q7 c(d3 d3Var) {
        nh5.a.g(null, d3Var != null);
        if (d3.d4(d3Var.h1())) {
            return null;
        }
        mo.c cVar = new mo.c(false);
        cVar.a(new h0(2, b2.l(d3Var)));
        return cVar;
    }

    public static void d(d3 d3Var) {
        nh5.a.g(null, d3Var != null);
        if (((int) d3Var.f61774x2) == 0) {
            ((u1) ((i3) j1.s(i3.class))).fa().i0(d3Var);
            ((u1) ((i3) j1.s(i3.class))).fa().m(d3Var.h1());
        }
        ((u1) ((i3) j1.s(i3.class))).fa().o0(d3Var.h1(), d3Var);
    }
}
