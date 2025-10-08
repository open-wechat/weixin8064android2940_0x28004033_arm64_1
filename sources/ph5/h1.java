package ph5;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* loaded from: classes7.dex */
public final class h1 implements g1 {

    /* renamed from: d, reason: collision with root package name */
    public final Map f327405d;

    /* renamed from: e, reason: collision with root package name */
    public final di5.l f327406e;

    public h1(Map map, di5.l lVar) {
        kotlin.jvm.internal.o.g(map, "map");
        kotlin.jvm.internal.o.g(lVar, "default");
        this.f327405d = map;
        this.f327406e = lVar;
    }

    @Override // java.util.Map
    public void clear() {
        this.f327405d.clear();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.f327405d.containsKey(obj);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return this.f327405d.containsValue(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return this.f327405d.entrySet();
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return this.f327405d.equals(obj);
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        return this.f327405d.get(obj);
    }

    @Override // java.util.Map
    public int hashCode() {
        return this.f327405d.hashCode();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.f327405d.isEmpty();
    }

    @Override // java.util.Map
    public final Set keySet() {
        return this.f327405d.keySet();
    }

    @Override // java.util.Map
    public Object put(Object obj, Object obj2) {
        return this.f327405d.put(obj, obj2);
    }

    @Override // java.util.Map
    public void putAll(Map from) {
        kotlin.jvm.internal.o.g(from, "from");
        this.f327405d.putAll(from);
    }

    @Override // java.util.Map
    public Object remove(Object obj) {
        return this.f327405d.remove(obj);
    }

    @Override // java.util.Map
    public final int size() {
        return this.f327405d.size();
    }

    public String toString() {
        return this.f327405d.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        return this.f327405d.values();
    }
}
