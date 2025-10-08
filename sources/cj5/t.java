package cj5;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f24361a;

    /* renamed from: b, reason: collision with root package name */
    public static final Map f24362b;

    static {
        t tVar = new t();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        f24361a = linkedHashMap;
        tVar.b(sj5.j.f356905r, tVar.a("java.util.ArrayList", "java.util.LinkedList"));
        tVar.b(sj5.j.f356906s, tVar.a("java.util.HashSet", "java.util.TreeSet", "java.util.LinkedHashSet"));
        tVar.b(sj5.j.f356907t, tVar.a("java.util.HashMap", "java.util.TreeMap", "java.util.LinkedHashMap", "java.util.concurrent.ConcurrentHashMap", "java.util.concurrent.ConcurrentSkipListMap"));
        tVar.b(sj5.b.l(new sj5.c("java.util.function.Function")), tVar.a("java.util.function.UnaryOperator"));
        tVar.b(sj5.b.l(new sj5.c("java.util.function.BiFunction")), tVar.a("java.util.function.BinaryOperator"));
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList.add(new oh5.l(((sj5.b) entry.getKey()).b(), ((sj5.b) entry.getValue()).b()));
        }
        f24362b = ph5.c1.o(arrayList);
    }

    public final List a(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(sj5.b.l(new sj5.c(str)));
        }
        return arrayList;
    }

    public final void b(sj5.b bVar, List list) {
        for (Object obj : list) {
            f24361a.put(obj, bVar);
        }
    }
}
