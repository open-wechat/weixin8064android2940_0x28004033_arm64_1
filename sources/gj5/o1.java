package gj5;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kk5.d3;
import kk5.x2;
import kk5.z2;
import ti5.x1;

/* loaded from: classes14.dex */
public final class o1 extends wi5.f {

    /* renamed from: q */
    public final fj5.l f247663q;

    /* renamed from: r */
    public final jj5.v f247664r;

    /* JADX WARN: Illegal instructions before constructor call */
    public o1(fj5.l c16, jj5.v javaTypeParameter, int i16, ti5.m containingDeclaration) {
        kotlin.jvm.internal.o.g(c16, "c");
        kotlin.jvm.internal.o.g(javaTypeParameter, "javaTypeParameter");
        kotlin.jvm.internal.o.g(containingDeclaration, "containingDeclaration");
        fj5.d dVar = c16.f229900a;
        super(dVar.f229866a, containingDeclaration, new fj5.h(c16, javaTypeParameter, false), sj5.g.k(((zi5.l0) javaTypeParameter).f445133a.getName()), d3.f291134f, false, i16, x1.f364928a, dVar.f229878m);
        this.f247663q = c16;
        this.f247664r = javaTypeParameter;
    }

    @Override // wi5.q
    public List s0(List bounds) {
        kk5.o0 o0VarA;
        kotlin.jvm.internal.o.g(bounds, "bounds");
        fj5.l lVar = this.f247663q;
        kj5.y0 y0Var = lVar.f229900a.f229883r;
        y0Var.getClass();
        ArrayList arrayList = new ArrayList(ph5.d0.q(bounds, 10));
        Iterator it = bounds.iterator();
        while (it.hasNext()) {
            kk5.o0 o0Var = (kk5.o0) it.next();
            kj5.x0 x0Var = kj5.x0.f290791d;
            kotlin.jvm.internal.o.g(o0Var, "<this>");
            if (!z2.c(o0Var, x0Var) && (o0VarA = y0Var.a(new kj5.c1(this, false, lVar, cj5.c.f24254i, false, 16, null), o0Var, ph5.p0.f327427d, null, false)) != null) {
                o0Var = o0VarA;
            }
            arrayList.add(o0Var);
        }
        return arrayList;
    }

    @Override // wi5.q
    public List u0() {
        Type[] bounds = ((zi5.l0) this.f247664r).f445133a.getBounds();
        kotlin.jvm.internal.o.f(bounds, "getBounds(...)");
        ArrayList arrayList = new ArrayList(bounds.length);
        for (Type type : bounds) {
            arrayList.add(new zi5.z(type));
        }
        zi5.z zVar = (zi5.z) ph5.n0.z0(arrayList);
        List list = arrayList;
        if (kotlin.jvm.internal.o.b(zVar != null ? zVar.f445154a : null, Object.class)) {
            list = ph5.p0.f327427d;
        }
        boolean zIsEmpty = list.isEmpty();
        fj5.l lVar = this.f247663q;
        if (zIsEmpty) {
            kk5.z0 z0VarF = lVar.f229900a.f229880o.h().f();
            kotlin.jvm.internal.o.f(z0VarF, "getAnyType(...)");
            kk5.z0 z0VarP = lVar.f229900a.f229880o.h().p();
            kotlin.jvm.internal.o.f(z0VarP, "getNullableAnyType(...)");
            return ph5.b0.c(kk5.r0.a(z0VarF, z0VarP));
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(lVar.f229904e.e((jj5.j) it.next(), hj5.b.a(x2.f291227e, false, false, this, 3, null)));
        }
        return arrayList2;
    }
}
