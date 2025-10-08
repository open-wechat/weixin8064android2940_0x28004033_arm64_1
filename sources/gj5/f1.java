package gj5;

import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kk5.x2;
import ti5.e2;
import ti5.r1;
import wi5.s1;

/* loaded from: classes14.dex */
public abstract class f1 extends dk5.t {

    /* renamed from: m */
    public static final /* synthetic */ ki5.v[] f247604m = {kotlin.jvm.internal.i0.e(new kotlin.jvm.internal.a0(kotlin.jvm.internal.i0.a(f1.class), "functionNamesLazy", "getFunctionNamesLazy()Ljava/util/Set;")), kotlin.jvm.internal.i0.e(new kotlin.jvm.internal.a0(kotlin.jvm.internal.i0.a(f1.class), "propertyNamesLazy", "getPropertyNamesLazy()Ljava/util/Set;")), kotlin.jvm.internal.i0.e(new kotlin.jvm.internal.a0(kotlin.jvm.internal.i0.a(f1.class), "classNamesLazy", "getClassNamesLazy()Ljava/util/Set;"))};

    /* renamed from: b */
    public final fj5.l f247605b;

    /* renamed from: c */
    public final f1 f247606c;

    /* renamed from: d */
    public final jk5.x f247607d;

    /* renamed from: e */
    public final jk5.x f247608e;

    /* renamed from: f */
    public final jk5.v f247609f;

    /* renamed from: g */
    public final jk5.w f247610g;

    /* renamed from: h */
    public final jk5.v f247611h;

    /* renamed from: i */
    public final jk5.x f247612i;

    /* renamed from: j */
    public final jk5.x f247613j;

    /* renamed from: k */
    public final jk5.x f247614k;

    /* renamed from: l */
    public final jk5.v f247615l;

    public f1(fj5.l c16, f1 f1Var) {
        kotlin.jvm.internal.o.g(c16, "c");
        this.f247605b = c16;
        this.f247606c = f1Var;
        fj5.d dVar = c16.f229900a;
        jk5.c0 c0Var = dVar.f229866a;
        t0 t0Var = new t0(this);
        ph5.p0 p0Var = ph5.p0.f327427d;
        jk5.u uVar = (jk5.u) c0Var;
        uVar.getClass();
        this.f247607d = new jk5.e(uVar, uVar, t0Var, p0Var);
        x0 x0Var = new x0(this);
        jk5.c0 c0Var2 = dVar.f229866a;
        this.f247608e = ((jk5.u) c0Var2).b(x0Var);
        this.f247609f = ((jk5.u) c0Var2).c(new w0(this));
        this.f247610g = ((jk5.u) c0Var2).d(new v0(this));
        this.f247611h = ((jk5.u) c0Var2).c(new z0(this));
        this.f247612i = ((jk5.u) c0Var2).b(new y0(this));
        this.f247613j = ((jk5.u) c0Var2).b(new b1(this));
        this.f247614k = ((jk5.u) c0Var2).b(new u0(this));
        this.f247615l = ((jk5.u) c0Var2).c(new a1(this));
    }

    @Override // dk5.t, dk5.s
    public Set b() {
        return (Set) jk5.b0.a(this.f247612i, this, f247604m[0]);
    }

    @Override // dk5.t, dk5.s
    public Set c() {
        return (Set) jk5.b0.a(this.f247614k, this, f247604m[2]);
    }

    @Override // dk5.t, dk5.s
    public Collection d(sj5.g name, bj5.a location) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(location, "location");
        return !b().contains(name) ? ph5.p0.f327427d : (Collection) ((jk5.r) this.f247611h).invoke(name);
    }

    @Override // dk5.t, dk5.s
    public Collection e(sj5.g name, bj5.a location) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(location, "location");
        return !g().contains(name) ? ph5.p0.f327427d : (Collection) ((jk5.r) this.f247615l).invoke(name);
    }

    @Override // dk5.t, dk5.w
    public Collection f(dk5.i kindFilter, di5.l nameFilter) {
        kotlin.jvm.internal.o.g(kindFilter, "kindFilter");
        kotlin.jvm.internal.o.g(nameFilter, "nameFilter");
        return (Collection) ((jk5.o) this.f247607d).invoke();
    }

    @Override // dk5.t, dk5.s
    public Set g() {
        return (Set) jk5.b0.a(this.f247613j, this, f247604m[1]);
    }

    public abstract Set h(dk5.i iVar, di5.l lVar);

    public abstract Set i(dk5.i iVar, di5.l lVar);

    public void j(Collection result, sj5.g name) {
        kotlin.jvm.internal.o.g(result, "result");
        kotlin.jvm.internal.o.g(name, "name");
    }

    public abstract d k();

    /* JADX WARN: Multi-variable type inference failed */
    public final kk5.o0 l(jj5.q method, fj5.l c16) {
        kotlin.jvm.internal.o.g(method, "method");
        kotlin.jvm.internal.o.g(c16, "c");
        Class<?> declaringClass = ((zi5.f0) method).c().getDeclaringClass();
        kotlin.jvm.internal.o.f(declaringClass, "getDeclaringClass(...)");
        hj5.a aVarA = hj5.b.a(x2.f291227e, declaringClass.isAnnotation(), false, null, 6, null);
        return c16.f229904e.e(((zi5.g0) method).g(), aVarA);
    }

    public abstract void m(Collection collection, sj5.g gVar);

    public abstract void n(sj5.g gVar, Collection collection);

    public abstract Set o(dk5.i iVar, di5.l lVar);

    public abstract r1 p();

    public abstract ti5.m q();

    public boolean r(ej5.h hVar) {
        kotlin.jvm.internal.o.g(hVar, "<this>");
        return true;
    }

    public abstract r0 s(jj5.q qVar, List list, kk5.o0 o0Var, List list2);

    /* JADX WARN: Multi-variable type inference failed */
    public final ej5.h t(jj5.q method) {
        kotlin.jvm.internal.o.g(method, "method");
        fj5.l lVar = this.f247605b;
        zi5.f0 f0Var = (zi5.f0) method;
        ej5.h hVarI0 = ej5.h.I0(q(), fj5.i.a(lVar, method), f0Var.d(), ((yi5.m) lVar.f229900a.f229875j).a(method), ((d) ((jk5.o) this.f247608e).invoke()).c(f0Var.d()) != null && ((ArrayList) ((zi5.g0) method).h()).isEmpty());
        kotlin.jvm.internal.o.g(lVar, "<this>");
        fj5.l lVar2 = new fj5.l(lVar.f229900a, new fj5.n(lVar, hVarI0, method, 0), lVar.f229902c);
        zi5.g0 g0Var = (zi5.g0) method;
        List typeParameters = g0Var.getTypeParameters();
        ArrayList arrayList = new ArrayList(ph5.d0.q(typeParameters, 10));
        Iterator it = ((ArrayList) typeParameters).iterator();
        while (it.hasNext()) {
            e2 e2VarA = lVar2.f229901b.a((jj5.v) it.next());
            kotlin.jvm.internal.o.d(e2VarA);
            arrayList.add(e2VarA);
        }
        s0 s0VarU = u(lVar2, hVarI0, g0Var.h());
        kk5.o0 o0VarL = l(method, lVar2);
        List list = s0VarU.f247693a;
        r0 r0VarS = s(method, arrayList, o0VarL, list);
        kk5.o0 o0Var = r0VarS.f247687b;
        hVarI0.H0(o0Var != null ? wj5.h.h(hVarI0, o0Var, ui5.i.f373303a) : null, p(), ph5.p0.f327427d, r0VarS.f247689d, r0VarS.f247688c, r0VarS.f247686a, ti5.t0.f364908d.a(false, Modifier.isAbstract(f0Var.c().getModifiers()), !Modifier.isFinal(f0Var.c().getModifiers())), cj5.h1.a(f0Var.f()), r0VarS.f247687b != null ? ph5.b1.d(new oh5.l(ej5.h.M, ph5.n0.V(list))) : ph5.q0.f327432d);
        hVarI0.J0(r0VarS.f247690e, s0VarU.f247694b);
        if (!(!r0VarS.f247691f.isEmpty())) {
            return hVarI0;
        }
        ((dj5.s) lVar2.f229900a.f229870e).getClass();
        throw new UnsupportedOperationException("Should not be called");
    }

    public String toString() {
        return "Lazy scope for " + q();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final s0 u(fj5.l c16, ti5.n0 function, List jValueParameters) {
        oh5.l lVar;
        boolean z16;
        sj5.g gVar;
        sj5.g gVarK;
        kotlin.jvm.internal.o.g(c16, "c");
        kotlin.jvm.internal.o.g(function, "function");
        kotlin.jvm.internal.o.g(jValueParameters, "jValueParameters");
        Iterable iterableW0 = ph5.n0.W0(jValueParameters);
        ArrayList arrayList = new ArrayList(ph5.d0.q(iterableW0, 10));
        Iterator it = ((ph5.v0) iterableW0).iterator();
        boolean z17 = false;
        while (true) {
            ph5.w0 w0Var = (ph5.w0) it;
            if (!w0Var.hasNext()) {
                return new s0(ph5.n0.Q0(arrayList), z17);
            }
            ph5.u0 u0Var = (ph5.u0) w0Var.next();
            int i16 = u0Var.f327446a;
            jj5.x xVar = (jj5.x) u0Var.f327447b;
            ui5.k kVarA = fj5.i.a(c16, xVar);
            hj5.a aVarA = hj5.b.a(x2.f291227e, false, false, null, 7, null);
            zi5.m0 m0Var = (zi5.m0) xVar;
            jj5.u uVar = m0Var.f445134a;
            boolean z18 = m0Var.f445137d;
            hj5.e eVar = c16.f229904e;
            fj5.d dVar = c16.f229900a;
            if (z18) {
                jj5.f fVar = uVar instanceof jj5.f ? (jj5.f) uVar : null;
                if (fVar == null) {
                    throw new AssertionError("Vararg parameter should be an array: " + xVar);
                }
                kk5.o0 o0VarC = eVar.c(fVar, aVarA, true);
                lVar = new oh5.l(o0VarC, dVar.f229880o.h().g(o0VarC));
            } else {
                lVar = new oh5.l(eVar.e(uVar, aVarA), null);
            }
            kk5.o0 o0Var = (kk5.o0) lVar.f319907d;
            kk5.o0 o0Var2 = (kk5.o0) lVar.f319908e;
            if (kotlin.jvm.internal.o.b(((wi5.v) function).getName().h(), "equals") && jValueParameters.size() == 1 && kotlin.jvm.internal.o.b(dVar.f229880o.h().p(), o0Var)) {
                gVarK = sj5.g.k("other");
            } else {
                String str = m0Var.f445136c;
                sj5.g gVarJ = str != null ? sj5.g.j(str) : null;
                if (gVarJ == null) {
                    z17 = true;
                }
                if (gVarJ == null) {
                    gVarK = sj5.g.k("p" + i16);
                } else {
                    z16 = z17;
                    gVar = gVarJ;
                    arrayList.add(new s1(function, null, i16, kVarA, gVar, o0Var, false, false, false, o0Var2, ((yi5.m) dVar.f229875j).a(xVar)));
                    z17 = z16;
                }
            }
            z16 = z17;
            gVar = gVarK;
            arrayList.add(new s1(function, null, i16, kVarA, gVar, o0Var, false, false, false, o0Var2, ((yi5.m) dVar.f229875j).a(xVar)));
            z17 = z16;
        }
    }
}
