package ti5;

import java.util.List;

/* loaded from: classes14.dex */
public abstract class l0 {
    public static final g a(v0 v0Var, sj5.b classId) {
        kotlin.jvm.internal.o.g(v0Var, "<this>");
        kotlin.jvm.internal.o.g(classId, "classId");
        j jVarB = b(v0Var, classId);
        if (jVarB instanceof g) {
            return (g) jVarB;
        }
        return null;
    }

    public static final j b(v0 v0Var, sj5.b classId) {
        kotlin.jvm.internal.o.g(v0Var, "<this>");
        kotlin.jvm.internal.o.g(classId, "classId");
        s.e.a(v0Var.o(wj5.c0.f392514a));
        sj5.c cVarH = classId.h();
        kotlin.jvm.internal.o.f(cVarH, "getPackageFqName(...)");
        k1 k1VarT = v0Var.T(cVarH);
        List listF = classId.i().f356868a.f();
        if (listF == null) {
            sj5.c.a(11);
            throw null;
        }
        dk5.s sVar = ((wi5.o0) k1VarT).f392394m;
        Object objV = ph5.n0.V(listF);
        kotlin.jvm.internal.o.f(objV, "first(...)");
        j jVarA = ((dk5.a) sVar).a((sj5.g) objV, bj5.d.f16557m);
        if (jVarA == null) {
            return null;
        }
        for (sj5.g gVar : listF.subList(1, listF.size())) {
            if (!(jVarA instanceof g)) {
                return null;
            }
            dk5.s sVarA = ((g) jVarA).A();
            kotlin.jvm.internal.o.d(gVar);
            j jVarA2 = sVarA.a(gVar, bj5.d.f16557m);
            jVarA = jVarA2 instanceof g ? (g) jVarA2 : null;
            if (jVarA == null) {
                return null;
            }
        }
        return jVarA;
    }

    public static final g c(v0 v0Var, sj5.b classId, c1 notFoundClasses) {
        kotlin.jvm.internal.o.g(v0Var, "<this>");
        kotlin.jvm.internal.o.g(classId, "classId");
        kotlin.jvm.internal.o.g(notFoundClasses, "notFoundClasses");
        g gVarA = a(v0Var, classId);
        return gVarA != null ? gVarA : notFoundClasses.a(classId, vk5.d0.v(vk5.d0.n(vk5.v.e(classId, j0.f364894d), k0.f364895d)));
    }
}
