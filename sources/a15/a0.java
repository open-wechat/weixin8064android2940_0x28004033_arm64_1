package a15;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import vr.y1;

@cv4.b
/* loaded from: classes.dex */
public final class a0 extends bv4.w implements y1 {
    public final Map aa(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (value instanceof Map) {
                    kotlin.jvm.internal.o.e(value, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any?>");
                    value = aa(kotlin.jvm.internal.m0.c(value));
                } else if (value instanceof List) {
                    Iterable iterable = (Iterable) value;
                    ArrayList arrayList = new ArrayList(ph5.d0.q(iterable, 10));
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        arrayList.add(da(it.next()));
                    }
                    value = ph5.n0.T0(arrayList);
                } else if (value instanceof Set) {
                    Iterable iterable2 = (Iterable) value;
                    ArrayList arrayList2 = new ArrayList(ph5.d0.q(iterable2, 10));
                    Iterator it5 = iterable2.iterator();
                    while (it5.hasNext()) {
                        arrayList2.add(da(it5.next()));
                    }
                    value = ph5.n0.V0(arrayList2);
                }
                linkedHashMap.put(str, value);
            }
        } catch (Exception e16) {
            linkedHashMap.put("copyParamsErr", e16.toString());
        }
        return linkedHashMap;
    }

    public final Object da(Object obj) {
        if (obj instanceof Map) {
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any?>");
            return aa(kotlin.jvm.internal.m0.c(obj));
        }
        if (obj instanceof List) {
            Iterable iterable = (Iterable) obj;
            ArrayList arrayList = new ArrayList(ph5.d0.q(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(da(it.next()));
            }
            return ph5.n0.T0(arrayList);
        }
        if (!(obj instanceof Set)) {
            return obj;
        }
        Iterable iterable2 = (Iterable) obj;
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(iterable2, 10));
        Iterator it5 = iterable2.iterator();
        while (it5.hasNext()) {
            arrayList2.add(da(it5.next()));
        }
        return ph5.n0.V0(arrayList2);
    }
}
