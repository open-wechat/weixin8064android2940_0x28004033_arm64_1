package q2;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;

/* loaded from: classes12.dex */
public final class s implements List, ei5.a {

    /* renamed from: d, reason: collision with root package name */
    public Object[] f332464d = new Object[16];

    /* renamed from: e, reason: collision with root package name */
    public long[] f332465e = new long[16];

    /* renamed from: f, reason: collision with root package name */
    public int f332466f = -1;

    /* renamed from: g, reason: collision with root package name */
    public int f332467g;

    @Override // java.util.List
    public void add(int i16, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public boolean addAll(int i16, Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.f332466f = -1;
        g();
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection elements) {
        kotlin.jvm.internal.o.g(elements, "elements");
        Iterator it = elements.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final long d() {
        long jA = t.a(Float.POSITIVE_INFINITY, false);
        int i16 = this.f332466f + 1;
        int iH = ph5.c0.h(this);
        if (i16 <= iH) {
            while (true) {
                long j16 = this.f332465e[i16];
                if (k.a(j16, jA) < 0) {
                    jA = j16;
                }
                if (Float.intBitsToFloat((int) (jA >> 32)) < 0.0f && k.b(jA)) {
                    return jA;
                }
                if (i16 == iH) {
                    break;
                }
                i16++;
            }
        }
        return jA;
    }

    public final void e(Object obj, float f16, boolean z16, di5.a childHitTest) {
        kotlin.jvm.internal.o.g(childHitTest, "childHitTest");
        int i16 = this.f332466f;
        int i17 = i16 + 1;
        this.f332466f = i17;
        Object[] objArr = this.f332464d;
        if (i17 >= objArr.length) {
            int length = objArr.length + 16;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, length);
            kotlin.jvm.internal.o.f(objArrCopyOf, "copyOf(this, newSize)");
            this.f332464d = objArrCopyOf;
            long[] jArrCopyOf = Arrays.copyOf(this.f332465e, length);
            kotlin.jvm.internal.o.f(jArrCopyOf, "copyOf(this, newSize)");
            this.f332465e = jArrCopyOf;
        }
        Object[] objArr2 = this.f332464d;
        int i18 = this.f332466f;
        objArr2[i18] = obj;
        this.f332465e[i18] = t.a(f16, z16);
        g();
        childHitTest.invoke();
        this.f332466f = i16;
    }

    public final void g() {
        int i16 = this.f332466f + 1;
        int iH = ph5.c0.h(this);
        if (i16 <= iH) {
            while (true) {
                this.f332464d[i16] = null;
                if (i16 == iH) {
                    break;
                } else {
                    i16++;
                }
            }
        }
        this.f332467g = this.f332466f + 1;
    }

    @Override // java.util.List
    public Object get(int i16) {
        return this.f332464d[i16];
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        int iH = ph5.c0.h(this);
        if (iH < 0) {
            return -1;
        }
        int i16 = 0;
        while (!kotlin.jvm.internal.o.b(this.f332464d[i16], obj)) {
            if (i16 == iH) {
                return -1;
            }
            i16++;
        }
        return i16;
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return this.f332467g == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new q(this, 0, 0, 0, 7, null);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        for (int iH = ph5.c0.h(this); -1 < iH; iH--) {
            if (kotlin.jvm.internal.o.b(this.f332464d[iH], obj)) {
                return iH;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        return new q(this, 0, 0, 0, 7, null);
    }

    @Override // java.util.List
    public Object remove(int i16) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public void replaceAll(UnaryOperator unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public Object set(int i16, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f332467g;
    }

    @Override // java.util.List
    public void sort(Comparator comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public List subList(int i16, int i17) {
        return new r(this, i16, i17);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return kotlin.jvm.internal.h.a(this);
    }

    @Override // java.util.List, java.util.Collection
    public boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public ListIterator listIterator(int i16) {
        return new q(this, i16, 0, 0, 6, null);
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray(Object[] array) {
        kotlin.jvm.internal.o.g(array, "array");
        return kotlin.jvm.internal.h.b(this, array);
    }
}
