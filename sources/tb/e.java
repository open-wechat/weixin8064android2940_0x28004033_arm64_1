package tb;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;

/* loaded from: classes11.dex */
public class e extends e0 {

    /* renamed from: f */
    public final transient Map f362905f;

    /* renamed from: g */
    public final /* synthetic */ r f362906g;

    public e(r rVar, Map map) {
        this.f362906g = rVar;
        this.f362905f = map;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        r rVar = this.f362906g;
        if (this.f362905f == rVar.f362937g) {
            rVar.b();
            return;
        }
        d dVar = new d(this);
        while (dVar.hasNext()) {
            dVar.next();
            dVar.remove();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        int i16 = h0.f362920a;
        Map map = this.f362905f;
        map.getClass();
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        return this == obj || this.f362905f.equals(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        Object obj2;
        int i16 = h0.f362920a;
        Map map = this.f362905f;
        map.getClass();
        try {
            obj2 = map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            obj2 = null;
        }
        Collection collection = (Collection) obj2;
        if (collection == null) {
            return null;
        }
        return this.f362906g.c(obj, collection);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        return this.f362905f.hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        r rVar = this.f362906g;
        Set set = rVar.f362940d;
        if (set != null) {
            return set;
        }
        Map map = rVar.f362937g;
        Set kVar = map instanceof SortedMap ? new k(rVar, (SortedMap) map) : new h(rVar, map);
        rVar.f362940d = kVar;
        return kVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        Collection collection = (Collection) this.f362905f.remove(obj);
        if (collection == null) {
            return null;
        }
        r rVar = this.f362906g;
        v vVar = (v) rVar;
        vVar.getClass();
        ArrayList arrayList = new ArrayList(vVar.f362943i);
        arrayList.addAll(collection);
        rVar.f362938h -= collection.size();
        collection.clear();
        return arrayList;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f362905f.size();
    }

    @Override // java.util.AbstractMap
    public String toString() {
        return this.f362905f.toString();
    }
}
