package qh5;

import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes14.dex */
public final class p extends ph5.k {

    /* renamed from: d, reason: collision with root package name */
    public final m f337180d;

    public p(m backing) {
        kotlin.jvm.internal.o.g(backing, "backing");
        this.f337180d = backing;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean addAll(Collection elements) {
        kotlin.jvm.internal.o.g(elements, "elements");
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.f337180d.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return this.f337180d.containsValue(obj);
    }

    @Override // ph5.k
    public int d() {
        return this.f337180d.f337173o;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return this.f337180d.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        m mVar = this.f337180d;
        mVar.getClass();
        return new l(mVar);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        int i16;
        m mVar = this.f337180d;
        mVar.c();
        int i17 = mVar.f337170i;
        while (true) {
            i16 = -1;
            i17--;
            if (i17 < 0) {
                break;
            }
            if (mVar.f337167f[i17] >= 0) {
                Object[] objArr = mVar.f337166e;
                kotlin.jvm.internal.o.d(objArr);
                if (kotlin.jvm.internal.o.b(objArr[i17], obj)) {
                    i16 = i17;
                    break;
                }
            }
        }
        if (i16 < 0) {
            return false;
        }
        mVar.k(i16);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection elements) {
        kotlin.jvm.internal.o.g(elements, "elements");
        this.f337180d.c();
        return super.removeAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection elements) {
        kotlin.jvm.internal.o.g(elements, "elements");
        this.f337180d.c();
        return super.retainAll(elements);
    }
}
