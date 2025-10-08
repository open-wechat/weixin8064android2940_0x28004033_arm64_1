package ph5;

import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

/* loaded from: classes12.dex */
public abstract class b1 extends a1 {
    public static final Map b(Map builder) {
        kotlin.jvm.internal.o.g(builder, "builder");
        qh5.m mVar = (qh5.m) builder;
        mVar.c();
        mVar.f337177s = true;
        if (mVar.f337173o > 0) {
            return mVar;
        }
        qh5.m mVar2 = qh5.m.f337164t;
        kotlin.jvm.internal.o.e(mVar2, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
        return mVar2;
    }

    public static final int c(int i16) {
        if (i16 < 0) {
            return i16;
        }
        if (i16 < 3) {
            return i16 + 1;
        }
        if (i16 < 1073741824) {
            return (int) ((i16 / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    public static final Map d(oh5.l pair) {
        kotlin.jvm.internal.o.g(pair, "pair");
        Map mapSingletonMap = Collections.singletonMap(pair.f319907d, pair.f319908e);
        kotlin.jvm.internal.o.f(mapSingletonMap, "singletonMap(...)");
        return mapSingletonMap;
    }

    public static final Map e(Map map) {
        kotlin.jvm.internal.o.g(map, "<this>");
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        kotlin.jvm.internal.o.f(mapSingletonMap, "with(...)");
        return mapSingletonMap;
    }

    public static final SortedMap f(Map map, Comparator comparator) {
        kotlin.jvm.internal.o.g(map, "<this>");
        kotlin.jvm.internal.o.g(comparator, "comparator");
        TreeMap treeMap = new TreeMap(comparator);
        treeMap.putAll(map);
        return treeMap;
    }
}
