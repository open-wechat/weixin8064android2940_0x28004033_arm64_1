package gj5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import ti5.v1;

/* loaded from: classes14.dex */
public final class m1 extends n1 {

    /* renamed from: p */
    public static final /* synthetic */ int f247657p = 0;

    /* renamed from: n */
    public final jj5.g f247658n;

    /* renamed from: o */
    public final ej5.c f247659o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(fj5.l c16, jj5.g jClass, ej5.c ownerDescriptor) {
        super(c16);
        kotlin.jvm.internal.o.g(c16, "c");
        kotlin.jvm.internal.o.g(jClass, "jClass");
        kotlin.jvm.internal.o.g(ownerDescriptor, "ownerDescriptor");
        this.f247658n = jClass;
        this.f247659o = ownerDescriptor;
    }

    @Override // dk5.t, dk5.w
    public ti5.j a(sj5.g name, bj5.a location) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(location, "location");
        return null;
    }

    @Override // gj5.f1
    public Set h(dk5.i kindFilter, di5.l lVar) {
        kotlin.jvm.internal.o.g(kindFilter, "kindFilter");
        return ph5.r0.f327433d;
    }

    @Override // gj5.f1
    public Set i(dk5.i kindFilter, di5.l lVar) {
        kotlin.jvm.internal.o.g(kindFilter, "kindFilter");
        Set setU0 = ph5.n0.U0(((d) ((jk5.o) this.f247608e).invoke()).a());
        ej5.c cVar = this.f247659o;
        m1 m1VarB = ej5.k.b(cVar);
        Set setB = m1VarB != null ? m1VarB.b() : null;
        if (setB == null) {
            setB = ph5.r0.f327433d;
        }
        setU0.addAll(setB);
        if (((zi5.x) this.f247658n).i()) {
            setU0.addAll(ph5.c0.i(qi5.x.f337558c, qi5.x.f337556a));
        }
        fj5.l lVar2 = this.f247605b;
        setU0.addAll(((bk5.a) lVar2.f229900a.f229889x).g(lVar2, cVar));
        return setU0;
    }

    @Override // gj5.f1
    public void j(Collection result, sj5.g name) {
        kotlin.jvm.internal.o.g(result, "result");
        kotlin.jvm.internal.o.g(name, "name");
        fj5.l lVar = this.f247605b;
        ((bk5.a) lVar.f229900a.f229889x).d(lVar, this.f247659o, name, result);
    }

    @Override // gj5.f1
    public d k() {
        return new b(this.f247658n, h1.f247625d);
    }

    @Override // gj5.f1
    public void m(Collection result, sj5.g name) {
        kotlin.jvm.internal.o.g(result, "result");
        kotlin.jvm.internal.o.g(name, "name");
        ej5.c cVar = this.f247659o;
        m1 m1VarB = ej5.k.b(cVar);
        Collection collectionV0 = m1VarB == null ? ph5.r0.f327433d : ph5.n0.V0(m1VarB.d(name, bj5.d.f16555h));
        ej5.c cVar2 = this.f247659o;
        fj5.d dVar = this.f247605b.f229900a;
        result.addAll(dj5.c.e(name, collectionV0, result, cVar2, dVar.f229871f, ((lk5.v) dVar.f229886u).f298642e));
        if (((zi5.x) this.f247658n).i()) {
            if (kotlin.jvm.internal.o.b(name, qi5.x.f337558c)) {
                v1 v1VarF = wj5.h.f(cVar);
                kotlin.jvm.internal.o.f(v1VarF, "createEnumValueOfMethod(...)");
                result.add(v1VarF);
            } else if (kotlin.jvm.internal.o.b(name, qi5.x.f337556a)) {
                v1 v1VarG = wj5.h.g(cVar);
                kotlin.jvm.internal.o.f(v1VarG, "createEnumValuesMethod(...)");
                result.add(v1VarG);
            }
        }
    }

    @Override // gj5.n1, gj5.f1
    public void n(sj5.g name, Collection result) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(result, "result");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        i1 i1Var = new i1(name);
        ej5.c cVar = this.f247659o;
        tk5.h.b(ph5.b0.c(cVar), g1.f247622a, new l1(cVar, linkedHashSet, i1Var));
        boolean z16 = !result.isEmpty();
        fj5.l lVar = this.f247605b;
        if (z16) {
            ej5.c cVar2 = this.f247659o;
            fj5.d dVar = lVar.f229900a;
            result.addAll(dj5.c.e(name, linkedHashSet, result, cVar2, dVar.f229871f, ((lk5.v) dVar.f229886u).f298642e));
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : linkedHashSet) {
                ti5.o1 o1VarV = v((ti5.o1) obj);
                Object arrayList = linkedHashMap.get(o1VarV);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(o1VarV, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                Collection collection = (Collection) ((Map.Entry) it.next()).getValue();
                ej5.c cVar3 = this.f247659o;
                fj5.d dVar2 = lVar.f229900a;
                ph5.h0.u(arrayList2, dj5.c.e(name, collection, result, cVar3, dVar2.f229871f, ((lk5.v) dVar2.f229886u).f298642e));
            }
            result.addAll(arrayList2);
        }
        if (((zi5.x) this.f247658n).i() && kotlin.jvm.internal.o.b(name, qi5.x.f337557b)) {
            tk5.a.a(result, wj5.h.e(cVar));
        }
    }

    @Override // gj5.f1
    public Set o(dk5.i kindFilter, di5.l lVar) {
        kotlin.jvm.internal.o.g(kindFilter, "kindFilter");
        Set setU0 = ph5.n0.U0(((d) ((jk5.o) this.f247608e).invoke()).d());
        j1 j1Var = j1.f247638d;
        ej5.c cVar = this.f247659o;
        tk5.h.b(ph5.b0.c(cVar), g1.f247622a, new l1(cVar, setU0, j1Var));
        if (((zi5.x) this.f247658n).i()) {
            setU0.add(qi5.x.f337557b);
        }
        return setU0;
    }

    @Override // gj5.f1
    public ti5.m q() {
        return this.f247659o;
    }

    public final ti5.o1 v(ti5.o1 o1Var) {
        ti5.c cVarJ = o1Var.j();
        cVarJ.getClass();
        if (cVarJ != ti5.c.FAKE_OVERRIDE) {
            return o1Var;
        }
        Collection collectionI = o1Var.i();
        kotlin.jvm.internal.o.f(collectionI, "getOverriddenDescriptors(...)");
        Collection<ti5.o1> collection = collectionI;
        ArrayList arrayList = new ArrayList(ph5.d0.q(collection, 10));
        for (ti5.o1 o1Var2 : collection) {
            kotlin.jvm.internal.o.d(o1Var2);
            arrayList.add(v(o1Var2));
        }
        return (ti5.o1) ph5.n0.x0(ph5.n0.O(arrayList));
    }
}
