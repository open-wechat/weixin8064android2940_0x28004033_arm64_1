package jl;

import androidx.lifecycle.c1;
import androidx.lifecycle.j1;
import bv4.n0;
import ll.o;

/* loaded from: classes7.dex */
public final class a {
    public a(kotlin.jvm.internal.i iVar) {
    }

    public final f a() {
        bv4.m mVarC = n0.c(o.class);
        kotlin.jvm.internal.o.e(mVarC, "null cannot be cast to non-null type com.tencent.mm.kernel.mvvm.MvvmFeatureService");
        ug0.o oVar = (ug0.o) mVarC;
        if (!ug0.g.class.isAssignableFrom(f.class)) {
            throw new IllegalArgumentException(oVar.getClass().getName().concat(" must extends FeatureServiceComponent"));
        }
        c1 c1VarA = new j1(oVar.getViewModel(), new ug0.e(oVar)).a(f.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        return (f) ((ug0.g) c1VarA);
    }
}
