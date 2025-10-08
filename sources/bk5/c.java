package bk5;

import dj5.n;
import dk5.s;
import fj5.k;
import gj5.i0;
import gj5.q0;
import jj5.z;
import kotlin.jvm.internal.o;
import ph5.n0;
import ti5.j;
import zi5.x;

/* loaded from: classes14.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final k f16867a;

    public c(k packageFragmentProvider, n javaResolverCache) {
        o.g(packageFragmentProvider, "packageFragmentProvider");
        o.g(javaResolverCache, "javaResolverCache");
        this.f16867a = packageFragmentProvider;
    }

    public final ti5.g a(jj5.g javaClass) {
        o.g(javaClass, "javaClass");
        x xVar = (x) javaClass;
        sj5.c cVarD = xVar.d();
        z[] zVarArr = z.f280431d;
        Class<?> declaringClass = xVar.f445152a.getDeclaringClass();
        x xVar2 = declaringClass != null ? new x(declaringClass) : null;
        if (xVar2 != null) {
            ti5.g gVarA = a(xVar2);
            s sVarA = gVarA != null ? gVarA.A() : null;
            j jVarA = sVarA != null ? sVarA.a(xVar.f(), bj5.d.f16558n) : null;
            if (jVarA instanceof ti5.g) {
                return (ti5.g) jVarA;
            }
            return null;
        }
        sj5.c cVarE = cVarD.e();
        o.f(cVarE, "parent(...)");
        i0 i0Var = (i0) n0.X(this.f16867a.c(cVarE));
        if (i0Var == null) {
            return null;
        }
        q0 q0Var = i0Var.f247631p.f247619d;
        q0Var.getClass();
        return q0Var.v(xVar.f(), javaClass);
    }
}
