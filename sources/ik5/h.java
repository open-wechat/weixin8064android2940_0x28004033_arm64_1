package ik5;

import gk5.t0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import ti5.v1;

/* loaded from: classes14.dex */
public final class h extends l0 {

    /* renamed from: g, reason: collision with root package name */
    public final lk5.l f270709g;

    /* renamed from: h, reason: collision with root package name */
    public final jk5.x f270710h;

    /* renamed from: i, reason: collision with root package name */
    public final jk5.x f270711i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ x f270712j;

    public h(x xVar, lk5.l kotlinTypeRefiner) {
        kotlin.jvm.internal.o.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        this.f270712j = xVar;
        gk5.t tVar = xVar.f270774r;
        nj5.o oVar = xVar.f270767h;
        List list = oVar.f312229w;
        kotlin.jvm.internal.o.f(list, "getFunctionList(...)");
        List list2 = oVar.f312230x;
        kotlin.jvm.internal.o.f(list2, "getPropertyList(...)");
        List list3 = oVar.f312231y;
        kotlin.jvm.internal.o.f(list3, "getTypeAliasList(...)");
        List list4 = oVar.f312223q;
        kotlin.jvm.internal.o.f(list4, "getNestedClassNameList(...)");
        pj5.g gVar = xVar.f270774r.f248041b;
        ArrayList arrayList = new ArrayList(ph5.d0.q(list4, 10));
        Iterator it = list4.iterator();
        while (it.hasNext()) {
            arrayList.add(t0.b(gVar, ((Number) it.next()).intValue()));
        }
        super(tVar, list, list2, list3, new d(arrayList));
        this.f270709g = kotlinTypeRefiner;
        this.f270710h = ((jk5.u) this.f270735b.f248040a.f248008a).b(new e(this));
        this.f270711i = ((jk5.u) this.f270735b.f248040a.f248008a).b(new g(this));
    }

    @Override // ik5.l0, dk5.t, dk5.w
    public ti5.j a(sj5.g name, bj5.a location) {
        ti5.g gVar;
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(location, "location");
        s(name, location);
        n nVar = this.f270712j.f270778v;
        return (nVar == null || (gVar = (ti5.g) ((jk5.q) nVar.f270744b).invoke(name)) == null) ? super.a(name, location) : gVar;
    }

    @Override // ik5.l0, dk5.t, dk5.s
    public Collection d(sj5.g name, bj5.a location) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(location, "location");
        s(name, location);
        return super.d(name, location);
    }

    @Override // ik5.l0, dk5.t, dk5.s
    public Collection e(sj5.g name, bj5.a location) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(location, "location");
        s(name, location);
        return super.e(name, location);
    }

    @Override // dk5.t, dk5.w
    public Collection f(dk5.i kindFilter, di5.l nameFilter) {
        kotlin.jvm.internal.o.g(kindFilter, "kindFilter");
        kotlin.jvm.internal.o.g(nameFilter, "nameFilter");
        return (Collection) ((jk5.o) this.f270710h).invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r1v3, types: [ph5.p0] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.ArrayList] */
    @Override // ik5.l0
    public void h(Collection result, di5.l nameFilter) {
        ?? arrayList;
        kotlin.jvm.internal.o.g(result, "result");
        kotlin.jvm.internal.o.g(nameFilter, "nameFilter");
        n nVar = this.f270712j.f270778v;
        if (nVar != null) {
            Set<sj5.g> setKeySet = ((LinkedHashMap) nVar.f270743a).keySet();
            arrayList = new ArrayList();
            for (sj5.g name : setKeySet) {
                kotlin.jvm.internal.o.g(name, "name");
                ti5.g gVar = (ti5.g) ((jk5.q) nVar.f270744b).invoke(name);
                if (gVar != null) {
                    arrayList.add(gVar);
                }
            }
        } else {
            arrayList = 0;
        }
        if (arrayList == 0) {
            arrayList = ph5.p0.f327427d;
        }
        result.addAll(arrayList);
    }

    @Override // ik5.l0
    public void j(sj5.g name, List functions) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(functions, "functions");
        ArrayList arrayList = new ArrayList();
        Iterator it = ((Collection) ((jk5.o) this.f270711i).invoke()).iterator();
        while (it.hasNext()) {
            arrayList.addAll(((kk5.o0) it.next()).U().d(name, bj5.d.f16553f));
        }
        gk5.t tVar = this.f270735b;
        functions.addAll(tVar.f248040a.f248021n.a(name, this.f270712j));
        ((lk5.v) tVar.f248040a.f248024q).f298642e.h(name, arrayList, new ArrayList(functions), this.f270712j, new f(functions));
    }

    @Override // ik5.l0
    public void k(sj5.g name, List descriptors) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(descriptors, "descriptors");
        ArrayList arrayList = new ArrayList();
        Iterator it = ((Collection) ((jk5.o) this.f270711i).invoke()).iterator();
        while (it.hasNext()) {
            arrayList.addAll(((kk5.o0) it.next()).U().e(name, bj5.d.f16553f));
        }
        ((lk5.v) this.f270735b.f248040a.f248024q).f298642e.h(name, arrayList, new ArrayList(descriptors), this.f270712j, new f(descriptors));
    }

    @Override // ik5.l0
    public sj5.b l(sj5.g name) {
        kotlin.jvm.internal.o.g(name, "name");
        return this.f270712j.f270770n.d(name);
    }

    @Override // ik5.l0
    public Set n() {
        List listA = this.f270712j.f270776t.a();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            Set setC = ((kk5.o0) it.next()).U().c();
            if (setC == null) {
                return null;
            }
            ph5.h0.u(linkedHashSet, setC);
        }
        return linkedHashSet;
    }

    @Override // ik5.l0
    public Set o() {
        x xVar = this.f270712j;
        List listA = xVar.f270776t.a();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            ph5.h0.u(linkedHashSet, ((kk5.o0) it.next()).U().b());
        }
        linkedHashSet.addAll(this.f270735b.f248040a.f248021n.d(xVar));
        return linkedHashSet;
    }

    @Override // ik5.l0
    public Set p() {
        List listA = this.f270712j.f270776t.a();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            ph5.h0.u(linkedHashSet, ((kk5.o0) it.next()).U().g());
        }
        return linkedHashSet;
    }

    @Override // ik5.l0
    public boolean r(v1 function) {
        kotlin.jvm.internal.o.g(function, "function");
        return this.f270735b.f248040a.f248022o.b(this.f270712j, function);
    }

    public void s(sj5.g name, bj5.a location) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(location, "location");
        kotlin.jvm.internal.o.g(this.f270735b.f248040a.f248016i, "<this>");
        x scopeOwner = this.f270712j;
        kotlin.jvm.internal.o.g(scopeOwner, "scopeOwner");
    }
}
