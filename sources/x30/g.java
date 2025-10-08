package x30;

import androidx.lifecycle.c1;
import androidx.lifecycle.j1;
import bv4.n0;

/* loaded from: classes7.dex */
public final class g {
    public g(kotlin.jvm.internal.i iVar) {
    }

    public final r a() {
        o30.r rVar = (o30.r) n0.c(o30.r.class);
        kotlin.jvm.internal.o.d(rVar);
        if (!ug0.g.class.isAssignableFrom(r.class)) {
            throw new IllegalArgumentException(rVar.getClass().getName().concat(" must extends FeatureServiceComponent"));
        }
        c1 c1VarA = new j1(rVar.getViewModel(), new ug0.e(rVar)).a(r.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        return (r) ((ug0.g) c1VarA);
    }
}
