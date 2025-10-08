package f00;

import androidx.lifecycle.c1;
import androidx.lifecycle.j1;
import bv4.n0;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class i {
    public i(kotlin.jvm.internal.i iVar) {
    }

    public final k a() {
        d00.e eVar = (d00.e) n0.c(d00.e.class);
        o.d(eVar);
        if (!ug0.g.class.isAssignableFrom(k.class)) {
            throw new IllegalArgumentException(eVar.getClass().getName().concat(" must extends FeatureServiceComponent"));
        }
        c1 c1VarA = new j1(eVar.getViewModel(), new ug0.e(eVar)).a(k.class);
        o.f(c1VarA, "get(...)");
        return (k) ((ug0.g) c1VarA);
    }
}
