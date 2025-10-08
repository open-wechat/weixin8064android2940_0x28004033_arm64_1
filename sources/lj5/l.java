package lj5;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import nj5.l1;
import nj5.s1;
import ti5.x1;

/* loaded from: classes14.dex */
public abstract class l implements gk5.h {

    /* renamed from: b */
    public static final i f298452b = new i(null);

    /* renamed from: a */
    public final k0 f298453a;

    public l(k0 kotlinClassFinder) {
        kotlin.jvm.internal.o.g(kotlinClassFinder, "kotlinClassFinder");
        this.f298453a = kotlinClassFinder;
    }

    public static /* synthetic */ List m(l lVar, gk5.x0 x0Var, u0 u0Var, boolean z16, boolean z17, Boolean bool, boolean z18, int i16, Object obj) {
        if (obj == null) {
            return lVar.l(x0Var, u0Var, (i16 & 4) != 0 ? false : z16, (i16 & 8) != 0 ? false : z17, (i16 & 16) != 0 ? null : bool, (i16 & 32) != 0 ? false : z18);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findClassAndLoadMemberAnnotations");
    }

    public static /* synthetic */ u0 o(l lVar, uj5.h0 h0Var, pj5.g gVar, pj5.k kVar, gk5.c cVar, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getCallableSignature");
        }
        if ((i16 & 16) != 0) {
            z16 = false;
        }
        return lVar.n(h0Var, gVar, kVar, cVar, z16);
    }

    @Override // gk5.h
    public List a(gk5.x0 container, uj5.h0 proto, gk5.c kind) {
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(proto, "proto");
        kotlin.jvm.internal.o.g(kind, "kind");
        if (kind == gk5.c.PROPERTY) {
            return s(container, (nj5.u0) proto, j.f298446d);
        }
        u0 u0VarO = o(this, proto, container.f248062a, container.f248063b, kind, false, 16, null);
        return u0VarO == null ? ph5.p0.f327427d : m(this, container, u0VarO, false, false, null, false, 60, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x007e  */
    @Override // gk5.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List b(gk5.x0 r11, uj5.h0 r12, gk5.c r13, int r14, nj5.y1 r15) {
        /*
            Method dump skipped, instructions count: 195
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: lj5.l.b(gk5.x0, uj5.h0, gk5.c, int, nj5.y1):java.util.List");
    }

    @Override // gk5.h
    public List d(gk5.x0 container, uj5.h0 proto, gk5.c kind) {
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(proto, "proto");
        kotlin.jvm.internal.o.g(kind, "kind");
        u0 u0VarO = o(this, proto, container.f248062a, container.f248063b, kind, false, 16, null);
        if (u0VarO == null) {
            return ph5.p0.f327427d;
        }
        return m(this, container, new u0(u0VarO.f298484a + "@0", null), false, false, null, false, 60, null);
    }

    @Override // gk5.h
    public List e(gk5.x0 container, nj5.u0 proto) {
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(proto, "proto");
        return s(container, proto, j.f298448f);
    }

    @Override // gk5.h
    public List f(gk5.x0 container, nj5.c0 proto) {
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(proto, "proto");
        String name = container.f248062a.getString(proto.f311952g);
        String strC = ((gk5.v0) container).f248056f.c();
        kotlin.jvm.internal.o.f(strC, "asString(...)");
        String desc = rj5.b.b(strC);
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(desc, "desc");
        return m(this, container, new u0(name + '#' + desc, null), false, false, null, false, 60, null);
    }

    @Override // gk5.h
    public List g(l1 proto, pj5.g nameResolver) {
        kotlin.jvm.internal.o.g(proto, "proto");
        kotlin.jvm.internal.o.g(nameResolver, "nameResolver");
        Object objF = proto.f(qj5.r.f337692f);
        kotlin.jvm.internal.o.f(objF, "getExtension(...)");
        Iterable<nj5.k> iterable = (Iterable) objF;
        ArrayList arrayList = new ArrayList(ph5.d0.q(iterable, 10));
        for (nj5.k kVar : iterable) {
            kotlin.jvm.internal.o.d(kVar);
            arrayList.add(((t) this).f298481f.a(kVar, nameResolver));
        }
        return arrayList;
    }

    @Override // gk5.h
    public List h(gk5.v0 container) {
        kotlin.jvm.internal.o.g(container, "container");
        x1 x1Var = container.f248064c;
        s0 s0Var = x1Var instanceof s0 ? (s0) x1Var : null;
        q0 q0Var = s0Var != null ? s0Var.f298478b : null;
        if (q0Var != null) {
            ArrayList arrayList = new ArrayList(1);
            yi5.c.f437109a.b(((yi5.g) q0Var).f437112a, new k(this, arrayList));
            return arrayList;
        }
        throw new IllegalStateException(("Class for loading annotations is not found: " + container.a()).toString());
    }

    @Override // gk5.h
    public List i(gk5.x0 container, nj5.u0 proto) {
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(proto, "proto");
        return s(container, proto, j.f298447e);
    }

    @Override // gk5.h
    public List k(s1 proto, pj5.g nameResolver) {
        kotlin.jvm.internal.o.g(proto, "proto");
        kotlin.jvm.internal.o.g(nameResolver, "nameResolver");
        Object objF = proto.f(qj5.r.f337694h);
        kotlin.jvm.internal.o.f(objF, "getExtension(...)");
        Iterable<nj5.k> iterable = (Iterable) objF;
        ArrayList arrayList = new ArrayList(ph5.d0.q(iterable, 10));
        for (nj5.k kVar : iterable) {
            kotlin.jvm.internal.o.d(kVar);
            arrayList.add(((t) this).f298481f.a(kVar, nameResolver));
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List l(gk5.x0 r9, lj5.u0 r10, boolean r11, boolean r12, java.lang.Boolean r13, boolean r14) {
        /*
            r8 = this;
            lj5.i r0 = lj5.l.f298452b
            lj5.k0 r6 = r8.f298453a
            r1 = r8
            lj5.t r1 = (lj5.t) r1
            rj5.g r7 = r1.f298482g
            r1 = r9
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            lj5.q0 r11 = r0.a(r1, r2, r3, r4, r5, r6, r7)
            if (r11 != 0) goto L2b
            boolean r11 = r9 instanceof gk5.v0
            r12 = 0
            if (r11 == 0) goto L2a
            gk5.v0 r9 = (gk5.v0) r9
            ti5.x1 r9 = r9.f248064c
            boolean r11 = r9 instanceof lj5.s0
            if (r11 == 0) goto L24
            lj5.s0 r9 = (lj5.s0) r9
            goto L25
        L24:
            r9 = r12
        L25:
            if (r9 == 0) goto L2a
            lj5.q0 r11 = r9.f298478b
            goto L2b
        L2a:
            r11 = r12
        L2b:
            ph5.p0 r9 = ph5.p0.f327427d
            if (r11 != 0) goto L30
            return r9
        L30:
            r12 = r8
            lj5.g r12 = (lj5.g) r12
            jk5.v r12 = r12.f298443c
            jk5.r r12 = (jk5.r) r12
            java.lang.Object r11 = r12.invoke(r11)
            lj5.n r11 = (lj5.n) r11
            java.util.Map r11 = r11.f298454a
            java.lang.Object r10 = r11.get(r10)
            java.util.List r10 = (java.util.List) r10
            if (r10 != 0) goto L48
            goto L49
        L48:
            r9 = r10
        L49:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: lj5.l.l(gk5.x0, lj5.u0, boolean, boolean, java.lang.Boolean, boolean):java.util.List");
    }

    public final u0 n(uj5.h0 proto, pj5.g nameResolver, pj5.k typeTable, gk5.c kind, boolean z16) {
        u0 u0Var;
        kotlin.jvm.internal.o.g(proto, "proto");
        kotlin.jvm.internal.o.g(nameResolver, "nameResolver");
        kotlin.jvm.internal.o.g(typeTable, "typeTable");
        kotlin.jvm.internal.o.g(kind, "kind");
        boolean z17 = proto instanceof nj5.r;
        t0 t0Var = u0.f298483b;
        if (z17) {
            rj5.e eVarA = rj5.j.f346674a.a((nj5.r) proto, nameResolver, typeTable);
            if (eVarA == null) {
                return null;
            }
            return t0Var.a(eVarA);
        }
        if (proto instanceof nj5.j0) {
            rj5.e eVarC = rj5.j.f346674a.c((nj5.j0) proto, nameResolver, typeTable);
            if (eVarC == null) {
                return null;
            }
            return t0Var.a(eVarC);
        }
        if (!(proto instanceof nj5.u0)) {
            return null;
        }
        uj5.u propertySignature = qj5.r.f337690d;
        kotlin.jvm.internal.o.f(propertySignature, "propertySignature");
        qj5.j jVar = (qj5.j) pj5.i.a((uj5.s) proto, propertySignature);
        if (jVar == null) {
            return null;
        }
        int iOrdinal = kind.ordinal();
        if (iOrdinal == 1) {
            return m.a((nj5.u0) proto, nameResolver, typeTable, true, true, z16);
        }
        if (iOrdinal == 2) {
            if (!((jVar.f337642e & 4) == 4)) {
                return null;
            }
            qj5.g gVar = jVar.f337645h;
            kotlin.jvm.internal.o.f(gVar, "getGetter(...)");
            String name = nameResolver.getString(gVar.f337629f);
            String desc = nameResolver.getString(gVar.f337630g);
            kotlin.jvm.internal.o.g(name, "name");
            kotlin.jvm.internal.o.g(desc, "desc");
            u0Var = new u0(name.concat(desc), null);
        } else {
            if (iOrdinal != 3) {
                return null;
            }
            if (!((jVar.f337642e & 8) == 8)) {
                return null;
            }
            qj5.g gVar2 = jVar.f337646i;
            kotlin.jvm.internal.o.f(gVar2, "getSetter(...)");
            String name2 = nameResolver.getString(gVar2.f337629f);
            String desc2 = nameResolver.getString(gVar2.f337630g);
            kotlin.jvm.internal.o.g(name2, "name");
            kotlin.jvm.internal.o.g(desc2, "desc");
            u0Var = new u0(name2.concat(desc2), null);
        }
        return u0Var;
    }

    public final boolean p(sj5.b classId) {
        kotlin.jvm.internal.o.g(classId, "classId");
        if (classId.g() == null || !kotlin.jvm.internal.o.b(classId.j().h(), "Container")) {
            return false;
        }
        q0 q0VarA = l0.a(this.f298453a, classId, ((t) this).f298482g);
        if (q0VarA == null) {
            return false;
        }
        Set set = pi5.a.f327720a;
        Class klass = ((yi5.g) q0VarA).f437112a;
        kotlin.jvm.internal.o.g(klass, "klass");
        Annotation[] declaredAnnotations = klass.getDeclaredAnnotations();
        kotlin.jvm.internal.o.f(declaredAnnotations, "getDeclaredAnnotations(...)");
        boolean z16 = false;
        for (Annotation annotation : declaredAnnotations) {
            kotlin.jvm.internal.o.d(annotation);
            sj5.b bVarA = zi5.i.a(ci5.a.b(ci5.a.a(annotation)));
            new yi5.b(annotation);
            sj5.c cVar = cj5.o0.f24321a;
            if (kotlin.jvm.internal.o.b(bVarA, cj5.o0.f24322b)) {
                z16 = true;
            }
        }
        return z16;
    }

    public abstract m0 q(sj5.b bVar, x1 x1Var, List list);

    public final m0 r(sj5.b annotationClassId, x1 source, List result) {
        kotlin.jvm.internal.o.g(annotationClassId, "annotationClassId");
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(result, "result");
        Set set = pi5.a.f327720a;
        if (pi5.a.f327720a.contains(annotationClassId)) {
            return null;
        }
        return q(annotationClassId, source, result);
    }

    public final List s(gk5.x0 x0Var, nj5.u0 u0Var, j jVar) {
        Boolean boolC = pj5.f.B.c(u0Var.f312337g);
        kotlin.jvm.internal.o.f(boolC, "get(...)");
        boolean zBooleanValue = boolC.booleanValue();
        boolean zD = rj5.j.d(u0Var);
        j jVar2 = j.f298446d;
        ph5.p0 p0Var = ph5.p0.f327427d;
        if (jVar == jVar2) {
            u0 u0VarB = m.b(u0Var, x0Var.f248062a, x0Var.f248063b, false, true, false, 40, null);
            return u0VarB == null ? p0Var : m(this, x0Var, u0VarB, true, false, Boolean.valueOf(zBooleanValue), zD, 8, null);
        }
        u0 u0VarB2 = m.b(u0Var, x0Var.f248062a, x0Var.f248063b, true, false, false, 48, null);
        if (u0VarB2 == null) {
            return p0Var;
        }
        return wk5.n0.A(u0VarB2.f298484a, "$delegate", false, 2, null) != (jVar == j.f298448f) ? p0Var : l(x0Var, u0VarB2, true, true, Boolean.valueOf(zBooleanValue), zD);
    }
}
