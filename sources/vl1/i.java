package vl1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes10.dex */
public final class i implements lf3.f {

    /* renamed from: a, reason: collision with root package name */
    public static final i f384241a = new i();

    @Override // lf3.f
    public final Map a(String str, int i16, Object obj) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Set setA = x.a(x.f384279a);
        ArrayList arrayList = new ArrayList();
        Iterator it = setA.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((Number) next).intValue() > 0) {
                arrayList.add(next);
            }
        }
        if (!(!arrayList.isEmpty())) {
            arrayList = null;
        }
        if (arrayList != null) {
            Object first = yh.j.b(((Number) ph5.n0.g0(arrayList)).intValue(), true).f225778a;
            kotlin.jvm.internal.o.f(first, "first");
            linkedHashMap.put("leak-stack", first);
        }
        return linkedHashMap;
    }
}
