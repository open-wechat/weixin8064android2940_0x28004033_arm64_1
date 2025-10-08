package kk5;

import java.util.Arrays;
import java.util.List;

/* loaded from: classes14.dex */
public abstract class r2 {
    public static final z0 a(o0 o0Var) {
        kotlin.jvm.internal.o.g(o0Var, "<this>");
        c3 c3VarZ0 = o0Var.z0();
        z0 z0Var = c3VarZ0 instanceof z0 ? (z0) c3VarZ0 : null;
        if (z0Var != null) {
            return z0Var;
        }
        throw new IllegalStateException(("This is should be simple type: " + o0Var).toString());
    }

    public static final z0 b(z0 z0Var, List newArguments, r1 newAttributes) {
        kotlin.jvm.internal.o.g(z0Var, "<this>");
        kotlin.jvm.internal.o.g(newArguments, "newArguments");
        kotlin.jvm.internal.o.g(newAttributes, "newAttributes");
        if (newArguments.isEmpty() && newAttributes == z0Var.v0()) {
            return z0Var;
        }
        if (newArguments.isEmpty()) {
            return z0Var.C0(newAttributes);
        }
        if (!(z0Var instanceof mk5.j)) {
            return r0.d(newAttributes, z0Var.w0(), newArguments, z0Var.x0(), null);
        }
        mk5.j jVar = (mk5.j) z0Var;
        c2 c2Var = jVar.f305713e;
        dk5.s sVar = jVar.f305714f;
        mk5.l lVar = jVar.f305715g;
        boolean z16 = jVar.f305717i;
        String[] strArr = jVar.f305718m;
        return new mk5.j(c2Var, sVar, lVar, newArguments, z16, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static o0 c(o0 o0Var, List newArguments, ui5.k newAnnotations, List newArgumentsForUpperBound, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            newArguments = o0Var.u0();
        }
        if ((i16 & 2) != 0) {
            newAnnotations = o0Var.getAnnotations();
        }
        if ((i16 & 4) != 0) {
            newArgumentsForUpperBound = newArguments;
        }
        kotlin.jvm.internal.o.g(o0Var, "<this>");
        kotlin.jvm.internal.o.g(newArguments, "newArguments");
        kotlin.jvm.internal.o.g(newAnnotations, "newAnnotations");
        kotlin.jvm.internal.o.g(newArgumentsForUpperBound, "newArgumentsForUpperBound");
        if ((newArguments.isEmpty() || newArguments == o0Var.u0()) && newAnnotations == o0Var.getAnnotations()) {
            return o0Var;
        }
        r1 r1VarV0 = o0Var.v0();
        if ((newAnnotations instanceof ui5.s) && newAnnotations.isEmpty()) {
            int i17 = ui5.k.Z0;
            newAnnotations = ui5.i.f373303a;
        }
        r1 r1VarA = s1.a(r1VarV0, newAnnotations);
        c3 c3VarZ0 = o0Var.z0();
        if (c3VarZ0 instanceof e0) {
            e0 e0Var = (e0) c3VarZ0;
            return r0.a(b(e0Var.f291144e, newArguments, r1VarA), b(e0Var.f291145f, newArgumentsForUpperBound, r1VarA));
        }
        if (c3VarZ0 instanceof z0) {
            return b((z0) c3VarZ0, newArguments, r1VarA);
        }
        throw new oh5.j();
    }

    public static /* synthetic */ z0 d(z0 z0Var, List list, r1 r1Var, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            list = z0Var.u0();
        }
        if ((i16 & 2) != 0) {
            r1Var = z0Var.v0();
        }
        return b(z0Var, list, r1Var);
    }
}
