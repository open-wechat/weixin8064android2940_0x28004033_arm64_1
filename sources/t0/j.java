package t0;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes12.dex */
public final class j implements Set {

    /* renamed from: d */
    public final /* synthetic */ m f360059d;

    public j(m mVar) {
        this.f360059d = mVar;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public void clear() {
        this.f360059d.a();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean contains(Object obj) {
        return this.f360059d.e(obj) >= 0;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(Collection collection) {
        Map mapC = this.f360059d.c();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!mapC.containsKey(it.next())) {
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
        m mVar = this.f360059d;
        int iHashCode = 0;
        for (int iD = mVar.d() - 1; iD >= 0; iD--) {
            Object objB = mVar.b(iD, 0);
            iHashCode += objB == null ? 0 : objB.hashCode();
        }
        return iHashCode;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean isEmpty() {
        return this.f360059d.d() == 0;
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new h(this.f360059d, 0);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean remove(Object obj) {
        m mVar = this.f360059d;
        int iE = mVar.e(obj);
        if (iE < 0) {
            return false;
        }
        mVar.h(iE);
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(Collection collection) {
        Map mapC = this.f360059d.c();
        int size = mapC.size();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            mapC.remove(it.next());
        }
        return size != mapC.size();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(Collection collection) {
        return m.k(this.f360059d.c(), collection);
    }

    @Override // java.util.Set, java.util.Collection
    public int size() {
        return this.f360059d.d();
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        return this.f360059d.l(objArr, 0);
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray() {
        m mVar = this.f360059d;
        int iD = mVar.d();
        Object[] objArr = new Object[iD];
        for (int i16 = 0; i16 < iD; i16++) {
            objArr[i16] = mVar.b(i16, 0);
        }
        return objArr;
    }
}
