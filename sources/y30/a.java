package y30;

import androidx.lifecycle.c1;
import androidx.lifecycle.j1;
import bv4.n0;
import kotlin.jvm.internal.o;
import o30.r;

/* loaded from: classes7.dex */
public final class a {
    public a(kotlin.jvm.internal.i iVar) {
    }

    public final m a() {
        r rVar = (r) n0.c(r.class);
        o.d(rVar);
        if (!ug0.g.class.isAssignableFrom(m.class)) {
            throw new IllegalArgumentException(rVar.getClass().getName().concat(" must extends FeatureServiceComponent"));
        }
        c1 c1VarA = new j1(rVar.getViewModel(), new ug0.e(rVar)).a(m.class);
        o.f(c1VarA, "get(...)");
        return (m) ((ug0.g) c1VarA);
    }
}
