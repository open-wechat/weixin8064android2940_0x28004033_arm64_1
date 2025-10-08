package dk5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kk5.o0;
import ph5.p0;
import ti5.n0;

/* loaded from: classes14.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ l f212245d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(l lVar) {
        super(0);
        this.f212245d = lVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v4, types: [ph5.p0] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.util.ArrayList] */
    @Override // di5.a
    public Object invoke() {
        Collection arrayList;
        l lVar = this.f212245d;
        List listH = lVar.h();
        ArrayList arrayList2 = new ArrayList(3);
        Collection collectionA = lVar.f212249b.g().a();
        kotlin.jvm.internal.o.f(collectionA, "getSupertypes(...)");
        ArrayList arrayList3 = new ArrayList();
        Iterator it = collectionA.iterator();
        while (it.hasNext()) {
            ph5.h0.u(arrayList3, v.a(((o0) it.next()).U(), null, null, 3, null));
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it5 = arrayList3.iterator();
        while (it5.hasNext()) {
            Object next = it5.next();
            if (next instanceof ti5.d) {
                arrayList4.add(next);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it6 = arrayList4.iterator();
        while (it6.hasNext()) {
            Object next2 = it6.next();
            sj5.g name = ((ti5.d) next2).getName();
            Object arrayList5 = linkedHashMap.get(name);
            if (arrayList5 == null) {
                arrayList5 = new ArrayList();
                linkedHashMap.put(name, arrayList5);
            }
            ((List) arrayList5).add(next2);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            sj5.g gVar = (sj5.g) entry.getKey();
            List list = (List) entry.getValue();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Object obj : list) {
                Boolean boolValueOf = Boolean.valueOf(((ti5.d) obj) instanceof n0);
                Object arrayList6 = linkedHashMap2.get(boolValueOf);
                if (arrayList6 == null) {
                    arrayList6 = new ArrayList();
                    linkedHashMap2.put(boolValueOf, arrayList6);
                }
                ((List) arrayList6).add(obj);
            }
            for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                boolean zBooleanValue = ((Boolean) entry2.getKey()).booleanValue();
                List list2 = (List) entry2.getValue();
                wj5.x xVar = wj5.x.f392541d;
                if (zBooleanValue) {
                    arrayList = new ArrayList();
                    for (Object obj2 : listH) {
                        if (kotlin.jvm.internal.o.b(((wi5.v) ((n0) obj2)).getName(), gVar)) {
                            arrayList.add(obj2);
                        }
                    }
                } else {
                    arrayList = p0.f327427d;
                }
                xVar.h(gVar, list2, arrayList, lVar.f212249b, new k(arrayList2, lVar));
            }
        }
        return ph5.n0.r0(listH, tk5.a.b(arrayList2));
    }
}
