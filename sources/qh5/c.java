package qh5;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import ph5.v;

/* loaded from: classes14.dex */
public final class c extends ph5.l implements RandomAccess, Serializable {

    /* renamed from: d, reason: collision with root package name */
    public Object[] f337145d;

    /* renamed from: e, reason: collision with root package name */
    public final int f337146e;

    /* renamed from: f, reason: collision with root package name */
    public int f337147f;

    /* renamed from: g, reason: collision with root package name */
    public final c f337148g;

    /* renamed from: h, reason: collision with root package name */
    public final e f337149h;

    public c(Object[] backing, int i16, int i17, c cVar, e root) {
        kotlin.jvm.internal.o.g(backing, "backing");
        kotlin.jvm.internal.o.g(root, "root");
        this.f337145d = backing;
        this.f337146e = i16;
        this.f337147f = i17;
        this.f337148g = cVar;
        this.f337149h = root;
        ((AbstractList) this).modCount = ((AbstractList) root).modCount;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        l();
        k();
        j(this.f337146e + this.f337147f, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection elements) {
        kotlin.jvm.internal.o.g(elements, "elements");
        l();
        k();
        int size = elements.size();
        h(this.f337146e + this.f337147f, elements, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        l();
        k();
        n(this.f337146e, this.f337147f);
    }

    @Override // ph5.l
    public int d() {
        k();
        return this.f337147f;
    }

    @Override // ph5.l
    public Object e(int i16) {
        l();
        k();
        int i17 = this.f337147f;
        if (i16 >= 0 && i16 < i17) {
            return m(this.f337146e + i16);
        }
        throw new IndexOutOfBoundsException("index: " + i16 + ", size: " + i17);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        k();
        if (obj != this) {
            if (obj instanceof List) {
                if (f.a(this.f337145d, this.f337146e, this.f337147f, (List) obj)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i16) {
        k();
        int i17 = this.f337147f;
        if (i16 >= 0 && i16 < i17) {
            return this.f337145d[this.f337146e + i16];
        }
        throw new IndexOutOfBoundsException("index: " + i16 + ", size: " + i17);
    }

    public final void h(int i16, Collection collection, int i17) {
        ((AbstractList) this).modCount++;
        e eVar = this.f337149h;
        c cVar = this.f337148g;
        if (cVar != null) {
            cVar.h(i16, collection, i17);
        } else {
            e eVar2 = e.f337154g;
            eVar.h(i16, collection, i17);
        }
        this.f337145d = eVar.f337155d;
        this.f337147f += i17;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        k();
        Object[] objArr = this.f337145d;
        int i16 = this.f337147f;
        int iHashCode = 1;
        for (int i17 = 0; i17 < i16; i17++) {
            Object obj = objArr[this.f337146e + i17];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        k();
        for (int i16 = 0; i16 < this.f337147f; i16++) {
            if (kotlin.jvm.internal.o.b(this.f337145d[this.f337146e + i16], obj)) {
                return i16;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        k();
        return this.f337147f == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator(0);
    }

    public final void j(int i16, Object obj) {
        ((AbstractList) this).modCount++;
        e eVar = this.f337149h;
        c cVar = this.f337148g;
        if (cVar != null) {
            cVar.j(i16, obj);
        } else {
            e eVar2 = e.f337154g;
            eVar.j(i16, obj);
        }
        this.f337145d = eVar.f337155d;
        this.f337147f++;
    }

    public final void k() {
        if (((AbstractList) this.f337149h).modCount != ((AbstractList) this).modCount) {
            throw new ConcurrentModificationException();
        }
    }

    public final void l() {
        if (this.f337149h.f337157f) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        k();
        for (int i16 = this.f337147f - 1; i16 >= 0; i16--) {
            if (kotlin.jvm.internal.o.b(this.f337145d[this.f337146e + i16], obj)) {
                return i16;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    public final Object m(int i16) {
        Object objM;
        ((AbstractList) this).modCount++;
        c cVar = this.f337148g;
        if (cVar != null) {
            objM = cVar.m(i16);
        } else {
            e eVar = e.f337154g;
            objM = this.f337149h.m(i16);
        }
        this.f337147f--;
        return objM;
    }

    public final void n(int i16, int i17) {
        if (i17 > 0) {
            ((AbstractList) this).modCount++;
        }
        c cVar = this.f337148g;
        if (cVar != null) {
            cVar.n(i16, i17);
        } else {
            e eVar = e.f337154g;
            this.f337149h.n(i16, i17);
        }
        this.f337147f -= i17;
    }

    public final int o(int i16, int i17, Collection collection, boolean z16) {
        int iO;
        c cVar = this.f337148g;
        if (cVar != null) {
            iO = cVar.o(i16, i17, collection, z16);
        } else {
            e eVar = e.f337154g;
            iO = this.f337149h.o(i16, i17, collection, z16);
        }
        if (iO > 0) {
            ((AbstractList) this).modCount++;
        }
        this.f337147f -= iO;
        return iO;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        l();
        k();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            e(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection elements) {
        kotlin.jvm.internal.o.g(elements, "elements");
        l();
        k();
        return o(this.f337146e, this.f337147f, elements, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection elements) {
        kotlin.jvm.internal.o.g(elements, "elements");
        l();
        k();
        return o(this.f337146e, this.f337147f, elements, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i16, Object obj) {
        l();
        k();
        int i17 = this.f337147f;
        if (i16 < 0 || i16 >= i17) {
            throw new IndexOutOfBoundsException("index: " + i16 + ", size: " + i17);
        }
        Object[] objArr = this.f337145d;
        int i18 = this.f337146e;
        Object obj2 = objArr[i18 + i16];
        objArr[i18 + i16] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public List subList(int i16, int i17) {
        ph5.h.f327404d.a(i16, i17, this.f337147f);
        return new c(this.f337145d, this.f337146e + i16, i17 - i16, this, this.f337149h);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] array) {
        kotlin.jvm.internal.o.g(array, "array");
        k();
        int length = array.length;
        int i16 = this.f337147f;
        int i17 = this.f337146e;
        if (length < i16) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(this.f337145d, i17, i16 + i17, array.getClass());
            kotlin.jvm.internal.o.f(objArrCopyOfRange, "copyOfRange(...)");
            return objArrCopyOfRange;
        }
        v.k(this.f337145d, array, 0, i17, i16 + i17);
        int i18 = this.f337147f;
        if (i18 < array.length) {
            array[i18] = null;
        }
        return array;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        k();
        return f.b(this.f337145d, this.f337146e, this.f337147f, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator(int i16) {
        k();
        int i17 = this.f337147f;
        if (i16 >= 0 && i16 <= i17) {
            return new b(this, i16);
        }
        throw new IndexOutOfBoundsException("index: " + i16 + ", size: " + i17);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i16, Object obj) {
        l();
        k();
        int i17 = this.f337147f;
        if (i16 >= 0 && i16 <= i17) {
            j(this.f337146e + i16, obj);
            return;
        }
        throw new IndexOutOfBoundsException("index: " + i16 + ", size: " + i17);
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i16, Collection elements) {
        kotlin.jvm.internal.o.g(elements, "elements");
        l();
        k();
        int i17 = this.f337147f;
        if (i16 >= 0 && i16 <= i17) {
            int size = elements.size();
            h(this.f337146e + i16, elements, size);
            return size > 0;
        }
        throw new IndexOutOfBoundsException("index: " + i16 + ", size: " + i17);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        k();
        Object[] objArr = this.f337145d;
        int i16 = this.f337147f;
        int i17 = this.f337146e;
        return v.r(objArr, i17, i16 + i17);
    }
}
