package ug0;

import androidx.lifecycle.c1;
import androidx.lifecycle.j1;

/* loaded from: classes6.dex */
public final class f {
    public f(kotlin.jvm.internal.i iVar) {
    }

    public final g a(o service, Class modelClass) {
        kotlin.jvm.internal.o.g(service, "service");
        kotlin.jvm.internal.o.g(modelClass, "modelClass");
        if (!g.class.isAssignableFrom(modelClass)) {
            throw new IllegalArgumentException(service.getClass().getName().concat(" must extends FeatureServiceComponent"));
        }
        c1 c1VarA = new j1(service.getViewModel(), new e(service)).a(modelClass);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        return (g) c1VarA;
    }
}
