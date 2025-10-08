package vk5;

import java.util.Iterator;

/* loaded from: classes8.dex */
public abstract class v extends p {
    public static final l a(Iterator it) {
        kotlin.jvm.internal.o.g(it, "<this>");
        return b(new q(it));
    }

    public static final l b(l lVar) {
        kotlin.jvm.internal.o.g(lVar, "<this>");
        return lVar instanceof a ? lVar : new a(lVar);
    }

    public static final l c(l lVar) {
        kotlin.jvm.internal.o.g(lVar, "<this>");
        r rVar = r.f384150d;
        if (!(lVar instanceof j0)) {
            return new i(lVar, s.f384151d, rVar);
        }
        j0 j0Var = (j0) lVar;
        return new i(j0Var.f384141a, j0Var.f384142b, rVar);
    }

    public static final l d(di5.a nextFunction) {
        kotlin.jvm.internal.o.g(nextFunction, "nextFunction");
        return b(new k(nextFunction, new t(nextFunction)));
    }

    public static final l e(Object obj, di5.l nextFunction) {
        kotlin.jvm.internal.o.g(nextFunction, "nextFunction");
        return obj == null ? e.f384110a : new k(new u(obj), nextFunction);
    }
}
