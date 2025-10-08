package is;

import androidx.lifecycle.c1;
import androidx.lifecycle.j1;
import bv4.n0;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class a {
    public a(kotlin.jvm.internal.i iVar) {
    }

    public final f a() {
        gs.e eVar = (gs.e) n0.c(gs.e.class);
        o.d(eVar);
        if (!ug0.g.class.isAssignableFrom(f.class)) {
            throw new IllegalArgumentException(eVar.getClass().getName().concat(" must extends FeatureServiceComponent"));
        }
        c1 c1VarA = new j1(eVar.getViewModel(), new ug0.e(eVar)).a(f.class);
        o.f(c1VarA, "get(...)");
        return (f) ((ug0.g) c1VarA);
    }
}
