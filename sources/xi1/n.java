package xi1;

import com.tencent.wechat.mm.biz.a4;
import com.tencent.wechat.mm.biz.e3;
import com.tencent.wechat.mm.biz.f2;
import com.tencent.wechat.mm.biz.o1;
import com.tencent.wechat.mm.biz.s1;
import com.tencent.wechat.mm.biz.t1;
import com.tencent.wechat.mm.biz.u1;
import com.tencent.wechat.mm.biz.v0;
import com.tencent.wechat.mm.biz.y0;

/* loaded from: classes4.dex */
public abstract class n {
    public static final t1 a(v0 v0Var) {
        a4 a4Var;
        f2 f2Var;
        u1 u1Var;
        kotlin.jvm.internal.o.g(v0Var, "<this>");
        y0 y0Var = v0Var.f203562e;
        if (y0Var == null || (a4Var = y0Var.f203648e) == null || (f2Var = a4Var.f203045s) == null || (u1Var = f2Var.f203158d) == null) {
            return null;
        }
        return u1Var.f203530d;
    }

    public static final int b(v0 v0Var) {
        int i16;
        kotlin.jvm.internal.o.g(v0Var, "<this>");
        if (f(v0Var)) {
            return 0;
        }
        if (!g(v0Var)) {
            if (e(v0Var)) {
                return 5;
            }
            return d(v0Var) ? 4 : 0;
        }
        o1 o1VarC = c(v0Var);
        if (o1VarC == null || (i16 = o1VarC.f203353i) == 0 || i16 == 3 || i16 == 5) {
            return 1;
        }
        switch (i16) {
        }
        return 1;
    }

    public static final o1 c(v0 v0Var) {
        a4 a4Var;
        e3 e3Var;
        s1 s1Var;
        kotlin.jvm.internal.o.g(v0Var, "<this>");
        y0 y0Var = v0Var.f203562e;
        if (y0Var == null || (a4Var = y0Var.f203648e) == null || (e3Var = a4Var.f203044r) == null || (s1Var = e3Var.f203145d) == null) {
            return null;
        }
        return s1Var.f203479d;
    }

    public static final boolean d(v0 v0Var) {
        kotlin.jvm.internal.o.g(v0Var, "<this>");
        return v0Var.f203567m == 4;
    }

    public static final boolean e(v0 v0Var) {
        kotlin.jvm.internal.o.g(v0Var, "<this>");
        return v0Var.f203567m == 3;
    }

    public static final boolean f(v0 v0Var) {
        kotlin.jvm.internal.o.g(v0Var, "<this>");
        return v0Var.f203567m == 0;
    }

    public static final boolean g(v0 v0Var) {
        kotlin.jvm.internal.o.g(v0Var, "<this>");
        return v0Var.f203567m == 2;
    }

    public static final boolean h(v0 v0Var) {
        kotlin.jvm.internal.o.g(v0Var, "<this>");
        return g(v0Var) || d(v0Var) || e(v0Var);
    }
}
