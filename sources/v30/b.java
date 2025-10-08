package v30;

import androidx.lifecycle.c1;
import androidx.lifecycle.j1;
import bv4.n0;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import o30.r;
import ug0.g;

/* loaded from: classes7.dex */
public final class b {
    public b(i iVar) {
    }

    public final e a() {
        r rVar = (r) n0.c(r.class);
        o.d(rVar);
        if (!g.class.isAssignableFrom(e.class)) {
            throw new IllegalArgumentException(rVar.getClass().getName().concat(" must extends FeatureServiceComponent"));
        }
        c1 c1VarA = new j1(rVar.getViewModel(), new ug0.e(rVar)).a(e.class);
        o.f(c1VarA, "get(...)");
        return (e) ((g) c1VarA);
    }
}
