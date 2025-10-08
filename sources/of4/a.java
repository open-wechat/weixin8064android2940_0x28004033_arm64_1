package of4;

import androidx.lifecycle.c1;
import ht4.i0;
import kotlin.jvm.internal.i;
import rg0.j1;
import ug0.h;
import ug0.k;

/* loaded from: classes4.dex */
public final class a {
    public a(i iVar) {
    }

    public final i0 a() {
        c1 c1VarA;
        synchronized (k.f372755i) {
            j1.b().c();
            if (!k.class.isAssignableFrom(b.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(j1.b().f345549g, new h()).a(b.class);
        }
        return ((b) c1VarA).L2();
    }
}
