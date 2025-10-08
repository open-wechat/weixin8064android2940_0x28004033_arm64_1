package ni5;

import java.util.Collection;

/* loaded from: classes14.dex */
public final class q2 extends u1 {

    /* renamed from: e, reason: collision with root package name */
    public final Class f311748e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f311749f;

    public q2(Class jClass) {
        kotlin.jvm.internal.o.g(jClass, "jClass");
        this.f311748e = jClass;
        this.f311749f = oh5.h.b(oh5.i.f319904e, new o2(this));
    }

    public boolean equals(Object obj) {
        if (obj instanceof q2) {
            if (kotlin.jvm.internal.o.b(this.f311748e, ((q2) obj).f311748e)) {
                return true;
            }
        }
        return false;
    }

    @Override // kotlin.jvm.internal.f
    public Class f() {
        return this.f311748e;
    }

    public int hashCode() {
        return this.f311748e.hashCode();
    }

    @Override // ni5.u1
    public Collection k() {
        return ph5.p0.f327427d;
    }

    @Override // ni5.u1
    public Collection l(sj5.g name) {
        kotlin.jvm.internal.o.g(name, "name");
        n2 n2Var = (n2) this.f311749f.getValue();
        n2Var.getClass();
        ki5.v vVar = n2.f311720g[1];
        Object objInvoke = n2Var.f311722d.invoke();
        kotlin.jvm.internal.o.f(objInvoke, "getValue(...)");
        return ((dk5.s) objInvoke).d(name, bj5.d.f16552e);
    }

    @Override // ni5.u1
    public ti5.o1 m(int i16) {
        oh5.o oVar = (oh5.o) ((n2) this.f311749f.getValue()).f311724f.getValue();
        if (oVar == null) {
            return null;
        }
        rj5.h hVar = (rj5.h) oVar.f319915d;
        nj5.o0 o0Var = (nj5.o0) oVar.f319916e;
        rj5.g gVar = (rj5.g) oVar.f319917f;
        uj5.u packageLocalVariable = qj5.r.f337700n;
        kotlin.jvm.internal.o.f(packageLocalVariable, "packageLocalVariable");
        nj5.u0 u0Var = (nj5.u0) pj5.i.b(o0Var, packageLocalVariable, i16);
        if (u0Var == null) {
            return null;
        }
        Class cls = this.f311748e;
        nj5.v1 v1Var = o0Var.f312240m;
        kotlin.jvm.internal.o.f(v1Var, "getTypeTable(...)");
        return (ti5.o1) o4.f(cls, u0Var, hVar, new pj5.k(v1Var), gVar, p2.f311741d);
    }

    @Override // ni5.u1
    public Class o() {
        Class cls = (Class) ((n2) this.f311749f.getValue()).f311723e.getValue();
        return cls == null ? this.f311748e : cls;
    }

    @Override // ni5.u1
    public Collection p(sj5.g name) {
        kotlin.jvm.internal.o.g(name, "name");
        n2 n2Var = (n2) this.f311749f.getValue();
        n2Var.getClass();
        ki5.v vVar = n2.f311720g[1];
        Object objInvoke = n2Var.f311722d.invoke();
        kotlin.jvm.internal.o.f(objInvoke, "getValue(...)");
        return ((dk5.s) objInvoke).e(name, bj5.d.f16552e);
    }

    public String toString() {
        return "file class " + zi5.i.a(this.f311748e).b();
    }
}
