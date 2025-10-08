package ni5;

import java.util.Collection;
import java.util.List;

/* loaded from: classes14.dex */
public final class k1 extends u1 implements ki5.d, l1, z3 {

    /* renamed from: g */
    public static final /* synthetic */ int f311699g = 0;

    /* renamed from: e */
    public final Class f311700e;

    /* renamed from: f */
    public final oh5.g f311701f;

    public k1(Class jClass) {
        kotlin.jvm.internal.o.g(jClass, "jClass");
        this.f311700e = jClass;
        this.f311701f = oh5.h.b(oh5.i.f319904e, new i1(this));
    }

    @Override // ki5.d
    public List a() {
        f1 f1Var = (f1) this.f311701f.getValue();
        f1Var.getClass();
        ki5.v vVar = f1.f311652o[7];
        Object objInvoke = f1Var.f311656f.invoke();
        kotlin.jvm.internal.o.f(objInvoke, "getValue(...)");
        return (List) objInvoke;
    }

    @Override // ki5.d
    public String d() {
        f1 f1Var = (f1) this.f311701f.getValue();
        f1Var.getClass();
        ki5.v vVar = f1.f311652o[3];
        return (String) f1Var.f311655e.invoke();
    }

    @Override // ki5.d
    public Collection e() {
        f1 f1Var = (f1) this.f311701f.getValue();
        f1Var.getClass();
        ki5.v vVar = f1.f311652o[16];
        Object objInvoke = f1Var.f311664n.invoke();
        kotlin.jvm.internal.o.f(objInvoke, "getValue(...)");
        return (Collection) objInvoke;
    }

    public boolean equals(Object obj) {
        return (obj instanceof k1) && kotlin.jvm.internal.o.b(ci5.a.c(this), ci5.a.c((ki5.d) obj));
    }

    @Override // kotlin.jvm.internal.f
    public Class f() {
        return this.f311700e;
    }

    @Override // ki5.d
    public String g() {
        f1 f1Var = (f1) this.f311701f.getValue();
        f1Var.getClass();
        ki5.v vVar = f1.f311652o[2];
        return (String) f1Var.f311654d.invoke();
    }

    public int hashCode() {
        return ci5.a.c(this).hashCode();
    }

    @Override // ki5.d
    public boolean isAbstract() {
        return h().f() == ti5.t0.f364912h;
    }

    @Override // ni5.u1
    public Collection k() {
        ti5.g gVarH = h();
        if (gVarH.j() == ti5.h.f364885e || gVarH.j() == ti5.h.f364889i) {
            return ph5.p0.f327427d;
        }
        Collection collectionP = gVarH.P();
        kotlin.jvm.internal.o.f(collectionP, "getConstructors(...)");
        return collectionP;
    }

    @Override // ni5.u1
    public Collection l(sj5.g name) {
        kotlin.jvm.internal.o.g(name, "name");
        dk5.s sVarX = x();
        bj5.d dVar = bj5.d.f16552e;
        return ph5.n0.r0(sVarX.d(name, dVar), y().d(name, dVar));
    }

    @Override // ni5.u1
    public ti5.o1 m(int i16) {
        Class<?> declaringClass;
        Class cls = this.f311700e;
        if (kotlin.jvm.internal.o.b(cls.getSimpleName(), "DefaultImpls") && (declaringClass = cls.getDeclaringClass()) != null && declaringClass.isInterface()) {
            ki5.d dVarA = kotlin.jvm.internal.i0.a(declaringClass);
            kotlin.jvm.internal.o.e(dVarA, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<*>");
            return ((k1) dVarA).m(i16);
        }
        ti5.g gVarH = h();
        ik5.x xVar = gVarH instanceof ik5.x ? (ik5.x) gVarH : null;
        if (xVar == null) {
            return null;
        }
        uj5.u classLocalVariable = qj5.r.f337696j;
        kotlin.jvm.internal.o.f(classLocalVariable, "classLocalVariable");
        nj5.u0 u0Var = (nj5.u0) pj5.i.b(xVar.f270767h, classLocalVariable, i16);
        if (u0Var == null) {
            return null;
        }
        Class cls2 = this.f311700e;
        gk5.t tVar = xVar.f270774r;
        return (ti5.o1) o4.f(cls2, u0Var, tVar.f248041b, tVar.f248043d, xVar.f270768i, j1.f311686d);
    }

    @Override // ni5.u1
    public Collection p(sj5.g name) {
        kotlin.jvm.internal.o.g(name, "name");
        dk5.s sVarX = x();
        bj5.d dVar = bj5.d.f16552e;
        return ph5.n0.r0(sVarX.e(name, dVar), y().e(name, dVar));
    }

    public String toString() {
        String str;
        StringBuilder sb6 = new StringBuilder("class ");
        sj5.b bVarV = v();
        sj5.c cVarH = bVarV.h();
        kotlin.jvm.internal.o.f(cVarH, "getPackageFqName(...)");
        if (cVarH.d()) {
            str = "";
        } else {
            str = cVarH.b() + '.';
        }
        String strB = bVarV.i().b();
        kotlin.jvm.internal.o.f(strB, "asString(...)");
        sb6.append(str + wk5.i0.s(strB, '.', '$', false, 4, null));
        return sb6.toString();
    }

    public final ti5.g u(sj5.b bVar, yi5.k kVar) {
        ti5.v0 v0Var = kVar.f437118a.f248009b;
        sj5.c cVarH = bVar.h();
        kotlin.jvm.internal.o.f(cVarH, "getPackageFqName(...)");
        wi5.y yVar = new wi5.y(v0Var, cVarH);
        sj5.g gVarJ = bVar.j();
        ti5.t0 t0Var = ti5.t0.f364909e;
        ti5.h hVar = ti5.h.f364884d;
        gk5.q qVar = kVar.f437118a;
        wi5.t tVar = new wi5.t(yVar, gVarJ, t0Var, hVar, ph5.b0.c(qVar.f248009b.h().k("Any").k()), ti5.x1.f364928a, false, qVar.f248008a);
        tVar.u0(new h1(tVar, qVar.f248008a), ph5.r0.f327433d, null);
        return tVar;
    }

    public final sj5.b v() {
        qi5.r rVarI;
        k4 k4Var = k4.f311706a;
        Class klass = this.f311700e;
        kotlin.jvm.internal.o.g(klass, "klass");
        if (klass.isArray()) {
            Class<?> componentType = klass.getComponentType();
            kotlin.jvm.internal.o.f(componentType, "getComponentType(...)");
            rVarI = componentType.isPrimitive() ? bk5.e.b(componentType.getSimpleName()).i() : null;
            return rVarI != null ? new sj5.b(qi5.x.f337566k, rVarI.f337516e) : sj5.b.l(qi5.w.f337537h.h());
        }
        if (kotlin.jvm.internal.o.b(klass, Void.TYPE)) {
            return k4.f311707b;
        }
        rVarI = klass.isPrimitive() ? bk5.e.b(klass.getSimpleName()).i() : null;
        if (rVarI != null) {
            return new sj5.b(qi5.x.f337566k, rVarI.f337515d);
        }
        sj5.b bVarA = zi5.i.a(klass);
        if (bVarA.f356866c) {
            return bVarA;
        }
        si5.d dVar = si5.d.f356677a;
        sj5.c cVarB = bVarA.b();
        kotlin.jvm.internal.o.f(cVarB, "asSingleFqName(...)");
        sj5.b bVarF = dVar.f(cVarB);
        return bVarF != null ? bVarF : bVarA;
    }

    @Override // ni5.l1
    /* renamed from: w */
    public ti5.g h() {
        return ((f1) this.f311701f.getValue()).a();
    }

    public final dk5.s x() {
        return h().k().U();
    }

    public final dk5.s y() {
        dk5.s sVarM0 = h().m0();
        kotlin.jvm.internal.o.f(sVarM0, "getStaticScope(...)");
        return sVarM0;
    }
}
