package si5;

import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import wk5.h0;
import wk5.n0;

/* loaded from: classes14.dex */
public final class d {

    /* renamed from: a */
    public static final d f356677a;

    /* renamed from: b */
    public static final String f356678b;

    /* renamed from: c */
    public static final String f356679c;

    /* renamed from: d */
    public static final String f356680d;

    /* renamed from: e */
    public static final String f356681e;

    /* renamed from: f */
    public static final sj5.b f356682f;

    /* renamed from: g */
    public static final sj5.c f356683g;

    /* renamed from: h */
    public static final sj5.b f356684h;

    /* renamed from: i */
    public static final HashMap f356685i;

    /* renamed from: j */
    public static final HashMap f356686j;

    /* renamed from: k */
    public static final HashMap f356687k;

    /* renamed from: l */
    public static final HashMap f356688l;

    /* renamed from: m */
    public static final HashMap f356689m;

    /* renamed from: n */
    public static final HashMap f356690n;

    /* renamed from: o */
    public static final List f356691o;

    static {
        d dVar = new d();
        f356677a = dVar;
        StringBuilder sb6 = new StringBuilder();
        ri5.i iVar = ri5.i.f346427c;
        sb6.append(iVar.f346431a.toString());
        sb6.append('.');
        sb6.append(iVar.f346432b);
        f356678b = sb6.toString();
        StringBuilder sb7 = new StringBuilder();
        ri5.j jVar = ri5.j.f346428c;
        sb7.append(jVar.f346431a.toString());
        sb7.append('.');
        sb7.append(jVar.f346432b);
        f356679c = sb7.toString();
        StringBuilder sb8 = new StringBuilder();
        ri5.l lVar = ri5.l.f346430c;
        sb8.append(lVar.f346431a.toString());
        sb8.append('.');
        sb8.append(lVar.f346432b);
        f356680d = sb8.toString();
        StringBuilder sb9 = new StringBuilder();
        ri5.k kVar = ri5.k.f346429c;
        sb9.append(kVar.f346431a.toString());
        sb9.append('.');
        sb9.append(kVar.f346432b);
        f356681e = sb9.toString();
        sj5.b bVarL = sj5.b.l(new sj5.c("kotlin.jvm.functions.FunctionN"));
        f356682f = bVarL;
        sj5.c cVarB = bVarL.b();
        kotlin.jvm.internal.o.f(cVarB, "asSingleFqName(...)");
        f356683g = cVarB;
        f356684h = sj5.j.f356902o;
        dVar.d(Class.class);
        f356685i = new HashMap();
        f356686j = new HashMap();
        f356687k = new HashMap();
        f356688l = new HashMap();
        f356689m = new HashMap();
        f356690n = new HashMap();
        sj5.b bVarL2 = sj5.b.l(qi5.w.B);
        sj5.c cVar = qi5.w.f337525J;
        sj5.c cVarH = bVarL2.h();
        sj5.c cVarH2 = bVarL2.h();
        kotlin.jvm.internal.o.f(cVarH2, "getPackageFqName(...)");
        sj5.c cVarA = sj5.f.a(cVar, cVarH2);
        c cVar2 = new c(dVar.d(Iterable.class), bVarL2, new sj5.b(cVarH, cVarA, false));
        sj5.b bVarL3 = sj5.b.l(qi5.w.A);
        sj5.c cVar3 = qi5.w.I;
        sj5.c cVarH3 = bVarL3.h();
        sj5.c cVarH4 = bVarL3.h();
        kotlin.jvm.internal.o.f(cVarH4, "getPackageFqName(...)");
        c cVar4 = new c(dVar.d(Iterator.class), bVarL3, new sj5.b(cVarH3, sj5.f.a(cVar3, cVarH4), false));
        sj5.b bVarL4 = sj5.b.l(qi5.w.C);
        sj5.c cVar5 = qi5.w.K;
        sj5.c cVarH5 = bVarL4.h();
        sj5.c cVarH6 = bVarL4.h();
        kotlin.jvm.internal.o.f(cVarH6, "getPackageFqName(...)");
        c cVar6 = new c(dVar.d(Collection.class), bVarL4, new sj5.b(cVarH5, sj5.f.a(cVar5, cVarH6), false));
        sj5.b bVarL5 = sj5.b.l(qi5.w.D);
        sj5.c cVar7 = qi5.w.L;
        sj5.c cVarH7 = bVarL5.h();
        sj5.c cVarH8 = bVarL5.h();
        kotlin.jvm.internal.o.f(cVarH8, "getPackageFqName(...)");
        c cVar8 = new c(dVar.d(List.class), bVarL5, new sj5.b(cVarH7, sj5.f.a(cVar7, cVarH8), false));
        sj5.b bVarL6 = sj5.b.l(qi5.w.F);
        sj5.c cVar9 = qi5.w.N;
        sj5.c cVarH9 = bVarL6.h();
        sj5.c cVarH10 = bVarL6.h();
        kotlin.jvm.internal.o.f(cVarH10, "getPackageFqName(...)");
        c cVar10 = new c(dVar.d(Set.class), bVarL6, new sj5.b(cVarH9, sj5.f.a(cVar9, cVarH10), false));
        sj5.b bVarL7 = sj5.b.l(qi5.w.E);
        sj5.c cVar11 = qi5.w.M;
        sj5.c cVarH11 = bVarL7.h();
        sj5.c cVarH12 = bVarL7.h();
        kotlin.jvm.internal.o.f(cVarH12, "getPackageFqName(...)");
        c cVar12 = new c(dVar.d(ListIterator.class), bVarL7, new sj5.b(cVarH11, sj5.f.a(cVar11, cVarH12), false));
        sj5.c cVar13 = qi5.w.G;
        sj5.b bVarL8 = sj5.b.l(cVar13);
        sj5.c cVar14 = qi5.w.O;
        sj5.c cVarH13 = bVarL8.h();
        sj5.c cVarH14 = bVarL8.h();
        kotlin.jvm.internal.o.f(cVarH14, "getPackageFqName(...)");
        c cVar15 = new c(dVar.d(Map.class), bVarL8, new sj5.b(cVarH13, sj5.f.a(cVar14, cVarH14), false));
        sj5.b bVarD = sj5.b.l(cVar13).d(qi5.w.H.f());
        sj5.c cVar16 = qi5.w.P;
        sj5.c cVarH15 = bVarD.h();
        sj5.c cVarH16 = bVarD.h();
        kotlin.jvm.internal.o.f(cVarH16, "getPackageFqName(...)");
        List<c> listI = ph5.c0.i(cVar2, cVar4, cVar6, cVar8, cVar10, cVar12, cVar15, new c(dVar.d(Map.Entry.class), bVarD, new sj5.b(cVarH15, sj5.f.a(cVar16, cVarH16), false)));
        f356691o = listI;
        dVar.c(Object.class, qi5.w.f337528b);
        dVar.c(String.class, qi5.w.f337536g);
        dVar.c(CharSequence.class, qi5.w.f337535f);
        dVar.a(dVar.d(Throwable.class), sj5.b.l(qi5.w.f337541l));
        dVar.c(Cloneable.class, qi5.w.f337532d);
        dVar.c(Number.class, qi5.w.f337539j);
        dVar.a(dVar.d(Comparable.class), sj5.b.l(qi5.w.f337542m));
        dVar.c(Enum.class, qi5.w.f337540k);
        dVar.a(dVar.d(Annotation.class), sj5.b.l(qi5.w.f337549t));
        for (c cVar17 : listI) {
            d dVar2 = f356677a;
            sj5.b bVar = cVar17.f356672a;
            sj5.b bVar2 = cVar17.f356673b;
            dVar2.a(bVar, bVar2);
            sj5.b bVar3 = cVar17.f356674c;
            sj5.c cVarB2 = bVar3.b();
            kotlin.jvm.internal.o.f(cVarB2, "asSingleFqName(...)");
            dVar2.b(cVarB2, bVar);
            f356689m.put(bVar3, bVar2);
            f356690n.put(bVar2, bVar3);
            sj5.c cVarB3 = bVar2.b();
            kotlin.jvm.internal.o.f(cVarB3, "asSingleFqName(...)");
            sj5.c cVarB4 = bVar3.b();
            kotlin.jvm.internal.o.f(cVarB4, "asSingleFqName(...)");
            sj5.e eVarI = bVar3.b().i();
            kotlin.jvm.internal.o.f(eVarI, "toUnsafe(...)");
            f356687k.put(eVarI, cVarB3);
            sj5.e eVarI2 = cVarB3.i();
            kotlin.jvm.internal.o.f(eVarI2, "toUnsafe(...)");
            f356688l.put(eVarI2, cVarB4);
        }
        for (bk5.e eVar : bk5.e.values()) {
            d dVar3 = f356677a;
            sj5.b bVarL9 = sj5.b.l(eVar.j());
            qi5.r rVarI = eVar.i();
            kotlin.jvm.internal.o.f(rVarI, "getPrimitiveType(...)");
            dVar3.a(bVarL9, sj5.b.l(qi5.x.f337566k.c(rVarI.f337515d)));
        }
        for (sj5.b bVar4 : qi5.e.f337490b) {
            f356677a.a(sj5.b.l(new sj5.c("kotlin.jvm.internal." + bVar4.j().h() + "CompanionObject")), bVar4.d(sj5.i.f356882b));
        }
        for (int i16 = 0; i16 < 23; i16++) {
            d dVar4 = f356677a;
            dVar4.a(sj5.b.l(new sj5.c("kotlin.jvm.functions.Function" + i16)), new sj5.b(qi5.x.f337566k, sj5.g.k("Function" + i16)));
            dVar4.b(new sj5.c(f356679c + i16), f356684h);
        }
        for (int i17 = 0; i17 < 22; i17++) {
            ri5.k kVar2 = ri5.k.f346429c;
            f356677a.b(new sj5.c((kVar2.f346431a.toString() + '.' + kVar2.f346432b) + i17), f356684h);
        }
        d dVar5 = f356677a;
        sj5.c cVarH17 = qi5.w.f337530c.h();
        kotlin.jvm.internal.o.f(cVarH17, "toSafe(...)");
        dVar5.b(cVarH17, dVar5.d(Void.class));
    }

    public final void a(sj5.b bVar, sj5.b bVar2) {
        sj5.e eVarI = bVar.b().i();
        kotlin.jvm.internal.o.f(eVarI, "toUnsafe(...)");
        f356685i.put(eVarI, bVar2);
        sj5.c cVarB = bVar2.b();
        kotlin.jvm.internal.o.f(cVarB, "asSingleFqName(...)");
        b(cVarB, bVar);
    }

    public final void b(sj5.c cVar, sj5.b bVar) {
        sj5.e eVarI = cVar.i();
        kotlin.jvm.internal.o.f(eVarI, "toUnsafe(...)");
        f356686j.put(eVarI, bVar);
    }

    public final void c(Class cls, sj5.e eVar) {
        sj5.c cVarH = eVar.h();
        kotlin.jvm.internal.o.f(cVarH, "toSafe(...)");
        a(d(cls), sj5.b.l(cVarH));
    }

    public final sj5.b d(Class cls) {
        if (!cls.isPrimitive()) {
            cls.isArray();
        }
        Class<?> declaringClass = cls.getDeclaringClass();
        return declaringClass == null ? sj5.b.l(new sj5.c(cls.getCanonicalName())) : d(declaringClass).d(sj5.g.k(cls.getSimpleName()));
    }

    public final boolean e(sj5.e eVar, String str) {
        String str2 = eVar.f356873a;
        if (str2 == null) {
            sj5.e.a(4);
            throw null;
        }
        String strI0 = n0.i0(str2, str, "");
        if (!(strI0.length() > 0) || n0.e0(strI0, '0', false, 2, null)) {
            return false;
        }
        Integer numG = h0.g(strI0);
        return numG != null && numG.intValue() >= 23;
    }

    public final sj5.b f(sj5.c fqName) {
        kotlin.jvm.internal.o.g(fqName, "fqName");
        return (sj5.b) f356685i.get(fqName.i());
    }

    public final sj5.b g(sj5.e kotlinFqName) {
        kotlin.jvm.internal.o.g(kotlinFqName, "kotlinFqName");
        boolean zE = e(kotlinFqName, f356678b);
        sj5.b bVar = f356682f;
        if (zE || e(kotlinFqName, f356680d)) {
            return bVar;
        }
        boolean zE2 = e(kotlinFqName, f356679c);
        sj5.b bVar2 = f356684h;
        return (zE2 || e(kotlinFqName, f356681e)) ? bVar2 : (sj5.b) f356686j.get(kotlinFqName);
    }
}
