package com.tencent.mm.protobuf;

import di5.p;
import di5.q;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class k extends LinkedHashMap {

    /* renamed from: d, reason: collision with root package name */
    public final di5.a f181707d;

    /* renamed from: e, reason: collision with root package name */
    public final q f181708e;

    /* renamed from: f, reason: collision with root package name */
    public final p f181709f;

    public k(di5.a onClear, q onPut, p onRemove) {
        o.g(onClear, "onClear");
        o.g(onPut, "onPut");
        o.g(onRemove, "onRemove");
        this.f181707d = onClear;
        this.f181708e = onPut;
        this.f181709f = onRemove;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        this.f181707d.invoke();
        super.clear();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        this.f181708e.invoke(obj, obj2, Boolean.valueOf(get(obj) != 0));
        return super.put(obj, obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void putAll(Map from) {
        o.g(from, "from");
        for (Map.Entry entry : from.entrySet()) {
            Object key = entry.getKey();
            this.f181708e.invoke(key, entry.getValue(), Boolean.valueOf(get(key) != 0));
        }
        super.putAll(from);
    }

    @Override // java.util.HashMap, java.util.Map
    public Object putIfAbsent(Object obj, Object obj2) {
        if (get(obj) == 0) {
            this.f181708e.invoke(obj, obj2, Boolean.FALSE);
        }
        return super.putIfAbsent(obj, obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        Object obj2 = get(obj);
        if (obj2 != null) {
            this.f181709f.invoke(obj, obj2);
        }
        return super.remove(obj);
    }

    @Override // java.util.HashMap, java.util.Map
    public boolean remove(Object obj, Object obj2) {
        this.f181709f.invoke(obj, obj2);
        return super.remove(obj, obj2);
    }
}
