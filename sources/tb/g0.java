package tb;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes11.dex */
public final class g0 extends AbstractCollection {

    /* renamed from: d, reason: collision with root package name */
    public final Map f362918d;

    public g0(Map map) {
        map.getClass();
        this.f362918d = map;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f362918d.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f362918d.containsValue(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        return this.f362918d.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        Iterator it = this.f362918d.entrySet().iterator();
        int i16 = h0.f362920a;
        return new z(it, c0.f362901d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        boolean z16;
        Map.Entry entry;
        try {
            return super.remove(obj);
        } catch (UnsupportedOperationException unused) {
            Map map = this.f362918d;
            Iterator it = map.entrySet().iterator();
            do {
                z16 = false;
                if (!it.hasNext()) {
                    return false;
                }
                entry = (Map.Entry) it.next();
                Object value = entry.getValue();
                if (obj == value || (obj != null && obj.equals(value))) {
                    z16 = true;
                }
            } while (!z16);
            map.remove(entry.getKey());
            return true;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        try {
            collection.getClass();
            return super.removeAll(collection);
        } catch (UnsupportedOperationException unused) {
            HashSet hashSet = new HashSet();
            Map map = this.f362918d;
            for (Map.Entry entry : map.entrySet()) {
                if (collection.contains(entry.getValue())) {
                    hashSet.add(entry.getKey());
                }
            }
            return map.keySet().removeAll(hashSet);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        try {
            collection.getClass();
            return super.retainAll(collection);
        } catch (UnsupportedOperationException unused) {
            HashSet hashSet = new HashSet();
            Map map = this.f362918d;
            for (Map.Entry entry : map.entrySet()) {
                if (collection.contains(entry.getValue())) {
                    hashSet.add(entry.getKey());
                }
            }
            return map.keySet().retainAll(hashSet);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f362918d.size();
    }
}
