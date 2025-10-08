package ti5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes14.dex */
public abstract class i2 {
    public static final m1 a(kk5.o0 o0Var, k kVar, int i16) {
        if (kVar == null || mk5.m.f(kVar)) {
            return null;
        }
        int size = kVar.l().size() + i16;
        if (kVar.q()) {
            List listSubList = o0Var.u0().subList(i16, size);
            m mVarE = kVar.e();
            return new m1(kVar, listSubList, a(o0Var, mVarE instanceof k ? (k) mVarE : null, size));
        }
        if (size != o0Var.u0().size()) {
            wj5.i.p(kVar);
        }
        return new m1(kVar, o0Var.u0().subList(i16, o0Var.u0().size()), null);
    }

    public static final List b(k kVar) {
        List parameters;
        Object next;
        kk5.c2 c2VarG;
        kotlin.jvm.internal.o.g(kVar, "<this>");
        List listL = kVar.l();
        kotlin.jvm.internal.o.f(listL, "getDeclaredTypeParameters(...)");
        if (!kVar.q() && !(kVar.e() instanceof b)) {
            return listL;
        }
        vk5.l lVarK = ak5.f.k(kVar);
        f2 f2Var = f2.f364881d;
        kotlin.jvm.internal.o.g(lVarK, "<this>");
        List listV = vk5.d0.v(vk5.d0.l(vk5.d0.h(new vk5.f0(lVarK, f2Var), g2.f364883d), h2.f364893d));
        Iterator it = ak5.f.k(kVar).iterator();
        while (true) {
            parameters = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (next instanceof g) {
                break;
            }
        }
        g gVar = (g) next;
        if (gVar != null && (c2VarG = gVar.g()) != null) {
            parameters = c2VarG.getParameters();
        }
        if (parameters == null) {
            parameters = ph5.p0.f327427d;
        }
        if (listV.isEmpty() && parameters.isEmpty()) {
            List listL2 = kVar.l();
            kotlin.jvm.internal.o.f(listL2, "getDeclaredTypeParameters(...)");
            return listL2;
        }
        List<e2> listR0 = ph5.n0.r0(listV, parameters);
        ArrayList arrayList = new ArrayList(ph5.d0.q(listR0, 10));
        for (e2 e2Var : listR0) {
            kotlin.jvm.internal.o.d(e2Var);
            arrayList.add(new e(e2Var, kVar, listL.size()));
        }
        return ph5.n0.r0(listL, arrayList);
    }
}
