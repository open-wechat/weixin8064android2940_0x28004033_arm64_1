package gj5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import ti5.v1;

/* loaded from: classes14.dex */
public final class z0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f1 f247708d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(f1 f1Var) {
        super(1);
        this.f247708d = f1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        sj5.g name = (sj5.g) obj;
        kotlin.jvm.internal.o.g(name, "name");
        f1 f1Var = this.f247708d;
        LinkedHashSet linkedHashSet = new LinkedHashSet((Collection) ((jk5.r) f1Var.f247609f).invoke(name));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : linkedHashSet) {
            String strA = lj5.w0.a((v1) obj2, false, false, 2, null);
            Object arrayList = linkedHashMap.get(strA);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(strA, arrayList);
            }
            ((List) arrayList).add(obj2);
        }
        for (List list : linkedHashMap.values()) {
            if (list.size() != 1) {
                Collection collectionA = wj5.b0.a(list, e1.f247601d);
                linkedHashSet.removeAll(list);
                linkedHashSet.addAll(collectionA);
            }
        }
        f1Var.m(linkedHashSet, name);
        fj5.l lVar = f1Var.f247605b;
        return ph5.n0.Q0(lVar.f229900a.f229883r.c(lVar, linkedHashSet));
    }
}
