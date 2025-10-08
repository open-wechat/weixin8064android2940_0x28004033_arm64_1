package qh5;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import ph5.v;

/* loaded from: classes14.dex */
public final class e extends ph5.l implements RandomAccess, Serializable {

    /* renamed from: g */
    public static final e f337154g;

    /* renamed from: d */
    public Object[] f337155d;

    /* renamed from: e */
    public int f337156e;

    /* renamed from: f */
    public boolean f337157f;

    static {
        e eVar = new e(0);
        eVar.f337157f = true;
        f337154g = eVar;
    }

    public e(int i16) {
        this.f337155d = f.c(i16);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        k();
        int i16 = this.f337156e;
        ((AbstractList) this).modCount++;
        l(i16, 1);
        this.f337155d[i16] = obj;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection elements) {
        kotlin.jvm.internal.o.g(elements, "elements");
        k();
        int size = elements.size();
        h(this.f337156e, elements, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        k();
        n(0, this.f337156e);
    }

    @Override // ph5.l
    public int d() {
        return this.f337156e;
    }

    @Override // ph5.l
    public Object e(int i16) {
        k();
        int i17 = this.f337156e;
        if (i16 >= 0 && i16 < i17) {
            return m(i16);
        }
        throw new IndexOutOfBoundsException("index: " + i16 + ", size: " + i17);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof List)) {
                return false;
            }
            if (!f.a(this.f337155d, 0, this.f337156e, (List) obj)) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i16) {
        int i17 = this.f337156e;
        if (i16 >= 0 && i16 < i17) {
            return this.f337155d[i16];
        }
        throw new IndexOutOfBoundsException("index: " + i16 + ", size: " + i17);
    }

    public final void h(int i16, Collection collection, int i17) {
        ((AbstractList) this).modCount++;
        l(i16, i17);
        Iterator it = collection.iterator();
        for (int i18 = 0; i18 < i17; i18++) {
            this.f337155d[i16 + i18] = it.next();
        }
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        Object[] objArr = this.f337155d;
        int i16 = this.f337156e;
        int iHashCode = 1;
        for (int i17 = 0; i17 < i16; i17++) {
            Object obj = objArr[0 + i17];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        for (int i16 = 0; i16 < this.f337156e; i16++) {
            if (kotlin.jvm.internal.o.b(this.f337155d[i16], obj)) {
                return i16;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return this.f337156e == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator(0);
    }

    public final void j(int i16, Object obj) {
        ((AbstractList) this).modCount++;
        l(i16, 1);
        this.f337155d[i16] = obj;
    }

    public final void k() {
        if (this.f337157f) {
            throw new UnsupportedOperationException();
        }
    }

    public final void l(int i16, int i17) {
        int i18 = this.f337156e + i17;
        if (i18 < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArr = this.f337155d;
        if (i18 > objArr.length) {
            int length = objArr.length;
            int i19 = length + (length >> 1);
            if (i19 - i18 < 0) {
                i19 = i18;
            }
            if (i19 - 2147483639 > 0) {
                i19 = i18 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            Object[] objArrCopyOf = Arrays.copyOf(objArr, i19);
            kotlin.jvm.internal.o.f(objArrCopyOf, "copyOf(...)");
            this.f337155d = objArrCopyOf;
        }
        Object[] objArr2 = this.f337155d;
        v.k(objArr2, objArr2, i16 + i17, i16, this.f337156e);
        this.f337156e += i17;
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        for (int i16 = this.f337156e - 1; i16 >= 0; i16--) {
            if (kotlin.jvm.internal.o.b(this.f337155d[i16], obj)) {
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
        ((AbstractList) this).modCount++;
        Object[] objArr = this.f337155d;
        Object obj = objArr[i16];
        v.k(objArr, objArr, i16, i16 + 1, this.f337156e);
        Object[] objArr2 = this.f337155d;
        int i17 = this.f337156e - 1;
        kotlin.jvm.internal.o.g(objArr2, "<this>");
        objArr2[i17] = null;
        this.f337156e--;
        return obj;
    }

    public final void n(int i16, int i17) {
        if (i17 > 0) {
            ((AbstractList) this).modCount++;
        }
        Object[] objArr = this.f337155d;
        v.k(objArr, objArr, i16, i16 + i17, this.f337156e);
        Object[] objArr2 = this.f337155d;
        int i18 = this.f337156e;
        f.d(objArr2, i18 - i17, i18);
        this.f337156e -= i17;
    }

    public final int o(int i16, int i17, Collection collection, boolean z16) {
        int i18 = 0;
        int i19 = 0;
        while (i18 < i17) {
            int i26 = i16 + i18;
            if (collection.contains(this.f337155d[i26]) == z16) {
                Object[] objArr = this.f337155d;
                i18++;
                objArr[i19 + i16] = objArr[i26];
                i19++;
            } else {
                i18++;
            }
        }
        int i27 = i17 - i19;
        Object[] objArr2 = this.f337155d;
        v.k(objArr2, objArr2, i16 + i19, i17 + i16, this.f337156e);
        Object[] objArr3 = this.f337155d;
        int i28 = this.f337156e;
        f.d(objArr3, i28 - i27, i28);
        if (i27 > 0) {
            ((AbstractList) this).modCount++;
        }
        this.f337156e -= i27;
        return i27;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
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
        k();
        return o(0, this.f337156e, elements, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection elements) {
        kotlin.jvm.internal.o.g(elements, "elements");
        k();
        return o(0, this.f337156e, elements, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i16, Object obj) {
        k();
        int i17 = this.f337156e;
        if (i16 >= 0 && i16 < i17) {
            Object[] objArr = this.f337155d;
            Object obj2 = objArr[i16];
            objArr[i16] = obj;
            return obj2;
        }
        throw new IndexOutOfBoundsException("index: " + i16 + ", size: " + i17);
    }

    @Override // java.util.AbstractList, java.util.List
    public List subList(int i16, int i17) {
        ph5.h.f327404d.a(i16, i17, this.f337156e);
        return new c(this.f337155d, i16, i17 - i16, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] array) {
        kotlin.jvm.internal.o.g(array, "array");
        int length = array.length;
        int i16 = this.f337156e;
        if (length < i16) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(this.f337155d, 0, i16, array.getClass());
            kotlin.jvm.internal.o.f(objArrCopyOfRange, "copyOfRange(...)");
            return objArrCopyOfRange;
        }
        v.k(this.f337155d, array, 0, 0, i16);
        int i17 = this.f337156e;
        if (i17 < array.length) {
            array[i17] = null;
        }
        return array;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return f.b(this.f337155d, 0, this.f337156e, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator(int i16) {
        int i17 = this.f337156e;
        if (i16 >= 0 && i16 <= i17) {
            return new d(this, i16);
        }
        throw new IndexOutOfBoundsException("index: " + i16 + ", size: " + i17);
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i16, Collection elements) {
        kotlin.jvm.internal.o.g(elements, "elements");
        k();
        int i17 = this.f337156e;
        if (i16 >= 0 && i16 <= i17) {
            int size = elements.size();
            h(i16, elements, size);
            return size > 0;
        }
        throw new IndexOutOfBoundsException("index: " + i16 + ", size: " + i17);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i16, Object obj) {
        k();
        int i17 = this.f337156e;
        if (i16 >= 0 && i16 <= i17) {
            ((AbstractList) this).modCount++;
            l(i16, 1);
            this.f337155d[i16] = obj;
        } else {
            throw new IndexOutOfBoundsException("index: " + i16 + ", size: " + i17);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return v.r(this.f337155d, 0, this.f337156e);
    }
}
