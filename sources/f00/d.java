package f00;

import androidx.lifecycle.c1;
import androidx.lifecycle.j1;
import bv4.n0;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class d {
    public d(kotlin.jvm.internal.i iVar) {
    }

    public final h a() {
        d00.e eVar = (d00.e) n0.c(d00.e.class);
        o.d(eVar);
        if (!ug0.g.class.isAssignableFrom(h.class)) {
            throw new IllegalArgumentException(eVar.getClass().getName().concat(" must extends FeatureServiceComponent"));
        }
        c1 c1VarA = new j1(eVar.getViewModel(), new ug0.e(eVar)).a(h.class);
        o.f(c1VarA, "get(...)");
        return (h) ((ug0.g) c1VarA);
    }
}
