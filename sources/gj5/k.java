package gj5;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kk5.d3;
import kk5.l2;
import kk5.x2;
import ti5.e2;
import ti5.x1;
import wi5.t1;

/* loaded from: classes14.dex */
public final class k implements ui5.c, ej5.j {

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ ki5.v[] f247639h = {kotlin.jvm.internal.i0.e(new kotlin.jvm.internal.a0(kotlin.jvm.internal.i0.a(k.class), "fqName", "getFqName()Lorg/jetbrains/kotlin/name/FqName;")), kotlin.jvm.internal.i0.e(new kotlin.jvm.internal.a0(kotlin.jvm.internal.i0.a(k.class), "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;")), kotlin.jvm.internal.i0.e(new kotlin.jvm.internal.a0(kotlin.jvm.internal.i0.a(k.class), "allValueArguments", "getAllValueArguments()Ljava/util/Map;"))};

    /* renamed from: a, reason: collision with root package name */
    public final fj5.l f247640a;

    /* renamed from: b, reason: collision with root package name */
    public final jj5.a f247641b;

    /* renamed from: c, reason: collision with root package name */
    public final jk5.y f247642c;

    /* renamed from: d, reason: collision with root package name */
    public final jk5.x f247643d;

    /* renamed from: e, reason: collision with root package name */
    public final ij5.a f247644e;

    /* renamed from: f, reason: collision with root package name */
    public final jk5.x f247645f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f247646g;

    public k(fj5.l c16, jj5.a javaAnnotation, boolean z16) {
        kotlin.jvm.internal.o.g(c16, "c");
        kotlin.jvm.internal.o.g(javaAnnotation, "javaAnnotation");
        this.f247640a = c16;
        this.f247641b = javaAnnotation;
        fj5.d dVar = c16.f229900a;
        this.f247642c = ((jk5.u) dVar.f229866a).e(new i(this));
        j jVar = new j(this);
        jk5.c0 c0Var = dVar.f229866a;
        this.f247643d = ((jk5.u) c0Var).b(jVar);
        this.f247644e = ((yi5.m) dVar.f229875j).a(javaAnnotation);
        this.f247645f = ((jk5.u) c0Var).b(new h(this));
        this.f247646g = z16;
    }

    @Override // ui5.c
    public sj5.c a() {
        jk5.y yVar = this.f247642c;
        ki5.v p16 = f247639h[0];
        kotlin.jvm.internal.o.g(yVar, "<this>");
        kotlin.jvm.internal.o.g(p16, "p");
        return (sj5.c) ((jk5.m) yVar).invoke();
    }

    @Override // ej5.j
    public boolean b() {
        return false;
    }

    @Override // ui5.c
    public Map c() {
        return (Map) jk5.b0.a(this.f247645f, this, f247639h[2]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final yj5.g d(jj5.b bVar) {
        yj5.g xVar;
        kk5.o0 o0VarH;
        if (bVar instanceof jj5.o) {
            return yj5.i.f437459a.b(((zi5.e0) ((jj5.o) bVar)).f445117b, null);
        }
        if (bVar instanceof jj5.m) {
            zi5.c0 c0Var = (zi5.c0) ((jj5.m) bVar);
            Class<?> enclosingClass = c0Var.f445112b.getClass();
            if (!enclosingClass.isEnum()) {
                enclosingClass = enclosingClass.getEnclosingClass();
            }
            kotlin.jvm.internal.o.d(enclosingClass);
            return new yj5.k(zi5.i.a(enclosingClass), sj5.g.k(c0Var.f445112b.name()));
        }
        boolean z16 = bVar instanceof jj5.e;
        fj5.l lVar = this.f247640a;
        if (z16) {
            Object obj = (jj5.e) bVar;
            sj5.g gVar = ((zi5.k) obj).f445131a;
            if (gVar == null) {
                gVar = cj5.p0.f24324b;
            }
            kotlin.jvm.internal.o.d(gVar);
            List listA = ((zi5.n) obj).a();
            kk5.z0 z0Var = (kk5.z0) jk5.b0.a(this.f247643d, this, f247639h[1]);
            kotlin.jvm.internal.o.f(z0Var, "<get-type>(...)");
            if (kk5.s0.a(z0Var)) {
                return null;
            }
            ti5.g gVarD = ak5.f.d(this);
            kotlin.jvm.internal.o.d(gVarD);
            ti5.q qVarB = dj5.c.b(gVar, gVarD);
            if (qVarB == null || (o0VarH = ((t1) qVarB).getType()) == null) {
                o0VarH = lVar.f229900a.f229880o.h().h(d3.f291134f, mk5.m.c(mk5.l.f305723J, new String[0]));
            }
            ArrayList arrayList = new ArrayList(ph5.d0.q(listA, 10));
            Iterator it = ((ArrayList) listA).iterator();
            while (it.hasNext()) {
                yj5.g gVarD2 = d((jj5.b) it.next());
                if (gVarD2 == null) {
                    gVarD2 = new yj5.z();
                }
                arrayList.add(gVarD2);
            }
            xVar = new yj5.d0(arrayList, o0VarH);
        } else {
            if (bVar instanceof jj5.c) {
                return new yj5.a(new k(lVar, new zi5.j(((zi5.l) ((jj5.c) bVar)).f445132b), false));
            }
            if (!(bVar instanceof jj5.h)) {
                return null;
            }
            Class type = ((zi5.y) ((jj5.h) bVar)).f445153b;
            kotlin.jvm.internal.o.g(type, "type");
            kk5.o0 o0VarE = lVar.f229904e.e(type.isPrimitive() ? new zi5.i0(type) : ((type instanceof GenericArrayType) || type.isArray()) ? new zi5.o(type) : type instanceof WildcardType ? new zi5.n0((WildcardType) type) : new zi5.z(type), hj5.b.a(x2.f291227e, false, false, null, 7, null));
            if (kk5.s0.a(o0VarE)) {
                return null;
            }
            kk5.o0 type2 = o0VarE;
            int i16 = 0;
            while (qi5.o.z(type2)) {
                type2 = ((l2) ph5.n0.x0(type2.u0())).getType();
                kotlin.jvm.internal.o.f(type2, "getType(...)");
                i16++;
            }
            ti5.j jVarI = type2.w0().i();
            if (jVarI instanceof ti5.g) {
                sj5.b bVarF = ak5.f.f(jVarI);
                if (bVarF == null) {
                    return new yj5.x(new yj5.u(o0VarE));
                }
                xVar = new yj5.x(bVarF, i16);
            } else {
                if (!(jVarI instanceof e2)) {
                    return null;
                }
                xVar = new yj5.x(sj5.b.l(qi5.w.f337528b.h()), 0);
            }
        }
        return xVar;
    }

    @Override // ui5.c
    public x1 getSource() {
        return this.f247644e;
    }

    @Override // ui5.c
    public kk5.o0 getType() {
        return (kk5.z0) jk5.b0.a(this.f247643d, this, f247639h[1]);
    }

    public String toString() {
        return vj5.s.r(vj5.s.f383640a, this, null, 2, null);
    }
}
