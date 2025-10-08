package gj5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes14.dex */
public class b implements d {

    /* renamed from: a */
    public final jj5.g f247575a;

    /* renamed from: b */
    public final di5.l f247576b;

    /* renamed from: c */
    public final di5.l f247577c;

    /* renamed from: d */
    public final Map f247578d;

    /* renamed from: e */
    public final Map f247579e;

    /* renamed from: f */
    public final Map f247580f;

    public b(jj5.g jClass, di5.l memberFilter) {
        kotlin.jvm.internal.o.g(jClass, "jClass");
        kotlin.jvm.internal.o.g(memberFilter, "memberFilter");
        this.f247575a = jClass;
        this.f247576b = memberFilter;
        a aVar = new a(this);
        this.f247577c = aVar;
        vk5.l lVarH = vk5.d0.h(ph5.n0.H(((zi5.x) jClass).e()), aVar);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        vk5.f fVar = new vk5.f((vk5.g) lVarH);
        while (fVar.hasNext()) {
            Object next = fVar.next();
            sj5.g gVarD = ((zi5.f0) ((jj5.q) next)).d();
            Object arrayList = linkedHashMap.get(gVarD);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(gVarD, arrayList);
            }
            ((List) arrayList).add(next);
        }
        this.f247578d = linkedHashMap;
        vk5.l lVarH2 = vk5.d0.h(ph5.n0.H(((zi5.x) this.f247575a).c()), this.f247576b);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        vk5.f fVar2 = new vk5.f((vk5.g) lVarH2);
        while (fVar2.hasNext()) {
            Object next2 = fVar2.next();
            linkedHashMap2.put(((zi5.f0) ((jj5.n) next2)).d(), next2);
        }
        this.f247579e = linkedHashMap2;
        Collection collectionG = ((zi5.x) this.f247575a).g();
        di5.l lVar = this.f247576b;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : collectionG) {
            if (((Boolean) lVar.invoke(obj)).booleanValue()) {
                arrayList2.add(obj);
            }
        }
        int iC = ph5.b1.c(ph5.d0.q(arrayList2, 10));
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(iC < 16 ? 16 : iC);
        for (Object obj2 : arrayList2) {
            linkedHashMap3.put(((zi5.f0) ((jj5.t) obj2)).d(), obj2);
        }
        this.f247580f = linkedHashMap3;
    }

    @Override // gj5.d
    public Set a() {
        vk5.l lVarH = vk5.d0.h(ph5.n0.H(((zi5.x) this.f247575a).e()), this.f247577c);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        vk5.f fVar = new vk5.f((vk5.g) lVarH);
        while (fVar.hasNext()) {
            linkedHashSet.add(((zi5.f0) ((jj5.q) fVar.next())).d());
        }
        return linkedHashSet;
    }

    @Override // gj5.d
    public Set b() {
        return ((LinkedHashMap) this.f247580f).keySet();
    }

    @Override // gj5.d
    public jj5.t c(sj5.g name) {
        kotlin.jvm.internal.o.g(name, "name");
        return (jj5.t) ((LinkedHashMap) this.f247580f).get(name);
    }

    @Override // gj5.d
    public Set d() {
        vk5.l lVarH = vk5.d0.h(ph5.n0.H(((zi5.x) this.f247575a).c()), this.f247576b);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        vk5.f fVar = new vk5.f((vk5.g) lVarH);
        while (fVar.hasNext()) {
            linkedHashSet.add(((zi5.f0) ((jj5.n) fVar.next())).d());
        }
        return linkedHashSet;
    }

    @Override // gj5.d
    public Collection e(sj5.g name) {
        kotlin.jvm.internal.o.g(name, "name");
        List list = (List) ((LinkedHashMap) this.f247578d).get(name);
        return list != null ? list : ph5.p0.f327427d;
    }

    @Override // gj5.d
    public jj5.n f(sj5.g name) {
        kotlin.jvm.internal.o.g(name, "name");
        return (jj5.n) ((LinkedHashMap) this.f247579e).get(name);
    }
}
