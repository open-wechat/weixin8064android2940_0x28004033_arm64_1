package s1;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ph5.c1;
import wk5.n0;

/* loaded from: classes10.dex */
public final class u implements s {

    /* renamed from: a */
    public final di5.l f351417a;

    /* renamed from: b */
    public final Map f351418b;

    /* renamed from: c */
    public final Map f351419c;

    public u(Map map, di5.l canBeSaved) {
        kotlin.jvm.internal.o.g(canBeSaved, "canBeSaved");
        this.f351417a = canBeSaved;
        Map mapR = map == null ? null : c1.r(map);
        this.f351418b = mapR == null ? new LinkedHashMap() : mapR;
        this.f351419c = new LinkedHashMap();
    }

    @Override // s1.s
    public Map a() {
        Map mapR = c1.r(this.f351418b);
        for (Map.Entry entry : ((LinkedHashMap) this.f351419c).entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            int i16 = 0;
            if (list.size() == 1) {
                Object objInvoke = ((di5.a) list.get(0)).invoke();
                if (objInvoke == null) {
                    continue;
                } else {
                    if (!b(objInvoke)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    mapR.put(str, ph5.c0.d(objInvoke));
                }
            } else {
                int size = list.size();
                ArrayList arrayList = new ArrayList(size);
                while (i16 < size) {
                    int i17 = i16 + 1;
                    Object objInvoke2 = ((di5.a) list.get(i16)).invoke();
                    if (objInvoke2 != null && !b(objInvoke2)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    arrayList.add(objInvoke2);
                    i16 = i17;
                }
                mapR.put(str, arrayList);
            }
        }
        return mapR;
    }

    @Override // s1.s
    public boolean b(Object value) {
        kotlin.jvm.internal.o.g(value, "value");
        return ((Boolean) this.f351417a.invoke(value)).booleanValue();
    }

    @Override // s1.s
    public Object c(String key) {
        kotlin.jvm.internal.o.g(key, "key");
        Map map = this.f351418b;
        List list = (List) map.remove(key);
        if (list == null || !(!list.isEmpty())) {
            return null;
        }
        if (list.size() > 1) {
            map.put(key, list.subList(1, list.size()));
        }
        return list.get(0);
    }

    @Override // s1.s
    public r d(String key, di5.a valueProvider) {
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(valueProvider, "valueProvider");
        if (!(!n0.K(key))) {
            throw new IllegalArgumentException("Registered key is empty or blank".toString());
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f351419c;
        Object arrayList = linkedHashMap.get(key);
        if (arrayList == null) {
            arrayList = new ArrayList();
            linkedHashMap.put(key, arrayList);
        }
        ((List) arrayList).add(valueProvider);
        return new t(this, key, valueProvider);
    }
}
