package ph5;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/* loaded from: classes8.dex */
public abstract class c1 extends b1 {
    public static final Object g(Map map, Object obj) {
        kotlin.jvm.internal.o.g(map, "<this>");
        if (map instanceof z0) {
            h1 h1Var = (h1) ((z0) map);
            Map map2 = h1Var.f327405d;
            Object obj2 = map2.get(obj);
            return (obj2 != null || map2.containsKey(obj)) ? obj2 : h1Var.f327406e.invoke(obj);
        }
        Object obj3 = map.get(obj);
        if (obj3 != null || map.containsKey(obj)) {
            return obj3;
        }
        throw new NoSuchElementException("Key " + obj + " is missing in the map.");
    }

    public static final HashMap h(oh5.l... pairs) {
        kotlin.jvm.internal.o.g(pairs, "pairs");
        HashMap map = new HashMap(b1.c(pairs.length));
        n(map, pairs);
        return map;
    }

    public static final LinkedHashMap i(oh5.l... pairs) {
        kotlin.jvm.internal.o.g(pairs, "pairs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(b1.c(pairs.length));
        n(linkedHashMap, pairs);
        return linkedHashMap;
    }

    public static final Map j(oh5.l... pairs) {
        kotlin.jvm.internal.o.g(pairs, "pairs");
        if (pairs.length <= 0) {
            return q0.f327432d;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b1.c(pairs.length));
        n(linkedHashMap, pairs);
        return linkedHashMap;
    }

    public static final Map k(oh5.l... pairs) {
        kotlin.jvm.internal.o.g(pairs, "pairs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(b1.c(pairs.length));
        n(linkedHashMap, pairs);
        return linkedHashMap;
    }

    public static final Map l(Map map, Map map2) {
        kotlin.jvm.internal.o.g(map, "<this>");
        kotlin.jvm.internal.o.g(map2, "map");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    public static final void m(Map map, Iterable pairs) {
        kotlin.jvm.internal.o.g(map, "<this>");
        kotlin.jvm.internal.o.g(pairs, "pairs");
        Iterator it = pairs.iterator();
        while (it.hasNext()) {
            oh5.l lVar = (oh5.l) it.next();
            map.put(lVar.f319907d, lVar.f319908e);
        }
    }

    public static final void n(Map map, oh5.l[] pairs) {
        kotlin.jvm.internal.o.g(map, "<this>");
        kotlin.jvm.internal.o.g(pairs, "pairs");
        for (oh5.l lVar : pairs) {
            map.put(lVar.f319907d, lVar.f319908e);
        }
    }

    public static final Map o(Iterable iterable) {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        boolean z16 = iterable instanceof Collection;
        q0 q0Var = q0.f327432d;
        if (!z16) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            p(iterable, linkedHashMap);
            int size = linkedHashMap.size();
            return size != 0 ? size != 1 ? linkedHashMap : b1.e(linkedHashMap) : q0Var;
        }
        Collection collection = (Collection) iterable;
        int size2 = collection.size();
        if (size2 == 0) {
            return q0Var;
        }
        if (size2 == 1) {
            return b1.d((oh5.l) (iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next()));
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(b1.c(collection.size()));
        p(iterable, linkedHashMap2);
        return linkedHashMap2;
    }

    public static final Map p(Iterable iterable, Map destination) {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        kotlin.jvm.internal.o.g(destination, "destination");
        m(destination, iterable);
        return destination;
    }

    public static final Map q(Map map) {
        kotlin.jvm.internal.o.g(map, "<this>");
        int size = map.size();
        return size != 0 ? size != 1 ? r(map) : b1.e(map) : q0.f327432d;
    }

    public static final Map r(Map map) {
        kotlin.jvm.internal.o.g(map, "<this>");
        return new LinkedHashMap(map);
    }
}
