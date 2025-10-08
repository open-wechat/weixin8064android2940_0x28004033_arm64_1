package t0;

import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes12.dex */
public final class l implements Collection {

    /* renamed from: d */
    public final /* synthetic */ m f360064d;

    public l(m mVar) {
        this.f360064d = mVar;
    }

    @Override // java.util.Collection
    public boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public void clear() {
        this.f360064d.a();
    }

    @Override // java.util.Collection
    public boolean contains(Object obj) {
        return this.f360064d.f(obj) >= 0;
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return this.f360064d.d() == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new h(this.f360064d, 1);
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        m mVar = this.f360064d;
        int iF = mVar.f(obj);
        if (iF < 0) {
            return false;
        }
        mVar.h(iF);
        return true;
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection collection) {
        m mVar = this.f360064d;
        int iD = mVar.d();
        int i16 = 0;
        boolean z16 = false;
        while (i16 < iD) {
            if (collection.contains(mVar.b(i16, 1))) {
                mVar.h(i16);
                i16--;
                iD--;
                z16 = true;
            }
            i16++;
        }
        return z16;
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection collection) {
        m mVar = this.f360064d;
        int iD = mVar.d();
        int i16 = 0;
        boolean z16 = false;
        while (i16 < iD) {
            if (!collection.contains(mVar.b(i16, 1))) {
                mVar.h(i16);
                i16--;
                iD--;
                z16 = true;
            }
            i16++;
        }
        return z16;
    }

    @Override // java.util.Collection
    public int size() {
        return this.f360064d.d();
    }

    @Override // java.util.Collection
    public Object[] toArray(Object[] objArr) {
        return this.f360064d.l(objArr, 1);
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        m mVar = this.f360064d;
        int iD = mVar.d();
        Object[] objArr = new Object[iD];
        for (int i16 = 0; i16 < iD; i16++) {
            objArr[i16] = mVar.b(i16, 1);
        }
        return objArr;
    }
}
