package q30;

import androidx.lifecycle.c1;
import androidx.lifecycle.j1;
import bv4.n0;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import o30.r;

/* loaded from: classes7.dex */
public final class a {
    public a(i iVar) {
    }

    public final f a() {
        r rVar = (r) n0.c(r.class);
        o.d(rVar);
        if (!ug0.g.class.isAssignableFrom(f.class)) {
            throw new IllegalArgumentException(rVar.getClass().getName().concat(" must extends FeatureServiceComponent"));
        }
        c1 c1VarA = new j1(rVar.getViewModel(), new ug0.e(rVar)).a(f.class);
        o.f(c1VarA, "get(...)");
        return (f) ((ug0.g) c1VarA);
    }
}
