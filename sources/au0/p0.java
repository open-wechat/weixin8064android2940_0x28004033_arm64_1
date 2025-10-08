package au0;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public final class p0 extends LinkedHashMap {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f9232d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(int i16) {
        super(i16);
        this.f9232d = i16;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof Integer) {
            return super.containsKey((Integer) obj);
        }
        return false;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof l0) {
            return super.containsValue((l0) obj);
        }
        return false;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof Integer) {
            return (l0) super.get((Integer) obj);
        }
        return null;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof Integer) ? obj2 : (l0) super.getOrDefault((Integer) obj, (l0) obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (obj instanceof Integer) {
            return (l0) super.remove((Integer) obj);
        }
        return null;
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry entry) {
        kotlin.jvm.internal.o.g(entry, "entry");
        return super.size() > this.f9232d;
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if ((obj instanceof Integer) && (obj2 instanceof l0)) {
            return super.remove((Integer) obj, (l0) obj2);
        }
        return false;
    }
}
