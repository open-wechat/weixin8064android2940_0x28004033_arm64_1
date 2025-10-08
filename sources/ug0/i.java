package ug0;

import androidx.lifecycle.c1;
import rg0.j1;

/* loaded from: classes3.dex */
public final class i {
    public i(kotlin.jvm.internal.i iVar) {
    }

    public final c1 a(Class modelClass) {
        c1 c1VarA;
        kotlin.jvm.internal.o.g(modelClass, "modelClass");
        synchronized (k.f372755i) {
            j1.b().c();
            if (!k.class.isAssignableFrom(modelClass)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(j1.b().f345549g, new h()).a(modelClass);
        }
        return c1VarA;
    }
}
