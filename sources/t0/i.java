package t0;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes12.dex */
public final class i implements Set {

    /* renamed from: d */
    public final /* synthetic */ m f360058d;

    public i(m mVar) {
        this.f360058d = mVar;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean addAll(Collection collection) {
        m mVar = this.f360058d;
        int iD = mVar.d();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            mVar.g(entry.getKey(), entry.getValue());
        }
        return iD != mVar.d();
    }

    @Override // java.util.Set, java.util.Collection
    public void clear() {
        this.f360058d.a();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        m mVar = this.f360058d;
        int iE = mVar.e(key);
        if (iE < 0) {
            return false;
        }
        Object objB = mVar.b(iE, 1);
        Object value = entry.getValue();
        return objB == value || (objB != null && objB.equals(value));
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean equals(Object obj) {
        return m.j(this, obj);
    }

    @Override // java.util.Set, java.util.Collection
    public int hashCode() {
        m mVar = this.f360058d;
        int iHashCode = 0;
        for (int iD = mVar.d() - 1; iD >= 0; iD--) {
            Object objB = mVar.b(iD, 0);
            Object objB2 = mVar.b(iD, 1);
            iHashCode += (objB == null ? 0 : objB.hashCode()) ^ (objB2 == null ? 0 : objB2.hashCode());
        }
        return iHashCode;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean isEmpty() {
        return this.f360058d.d() == 0;
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new k(this.f360058d);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public int size() {
        return this.f360058d.d();
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        throw new UnsupportedOperationException();
    }
}
