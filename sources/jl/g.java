package jl;

import androidx.lifecycle.c1;
import androidx.lifecycle.j1;
import bv4.n0;
import ll.o;

/* loaded from: classes7.dex */
public final class g {
    public g(kotlin.jvm.internal.i iVar) {
    }

    public final j a() {
        o oVar = (o) n0.c(o.class);
        kotlin.jvm.internal.o.d(oVar);
        if (!ug0.g.class.isAssignableFrom(j.class)) {
            throw new IllegalArgumentException(oVar.getClass().getName().concat(" must extends FeatureServiceComponent"));
        }
        c1 c1VarA = new j1(oVar.getViewModel(), new ug0.e(oVar)).a(j.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        return (j) ((ug0.g) c1VarA);
    }
}
