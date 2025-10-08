package ph5;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes8.dex */
public final class q extends l {

    /* renamed from: g */
    public static final Object[] f327428g = new Object[0];

    /* renamed from: d */
    public int f327429d;

    /* renamed from: e */
    public Object[] f327430e;

    /* renamed from: f */
    public int f327431f;

    public q(int i16) {
        Object[] objArr;
        if (i16 == 0) {
            objArr = f327428g;
        } else {
            if (i16 <= 0) {
                throw new IllegalArgumentException("Illegal Capacity: " + i16);
            }
            objArr = new Object[i16];
        }
        this.f327430e = objArr;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i16, Object obj) {
        int i17 = this.f327431f;
        if (i16 < 0 || i16 > i17) {
            throw new IndexOutOfBoundsException("index: " + i16 + ", size: " + i17);
        }
        if (i16 == i17) {
            addLast(obj);
            return;
        }
        if (i16 == 0) {
            addFirst(obj);
            return;
        }
        o();
        h(this.f327431f + 1);
        int iN = n(this.f327429d + i16);
        int i18 = this.f327431f;
        if (i16 < ((i18 + 1) >> 1)) {
            int iM = iN == 0 ? z.M(this.f327430e) : iN - 1;
            int i19 = this.f327429d;
            int iM2 = i19 == 0 ? z.M(this.f327430e) : i19 - 1;
            int i26 = this.f327429d;
            if (iM >= i26) {
                Object[] objArr = this.f327430e;
                objArr[iM2] = objArr[i26];
                v.k(objArr, objArr, i26, i26 + 1, iM + 1);
            } else {
                Object[] objArr2 = this.f327430e;
                v.k(objArr2, objArr2, i26 - 1, i26, objArr2.length);
                Object[] objArr3 = this.f327430e;
                objArr3[objArr3.length - 1] = objArr3[0];
                v.k(objArr3, objArr3, 0, 1, iM + 1);
            }
            this.f327430e[iM] = obj;
            this.f327429d = iM2;
        } else {
            int iN2 = n(this.f327429d + i18);
            if (iN < iN2) {
                Object[] objArr4 = this.f327430e;
                v.k(objArr4, objArr4, iN + 1, iN, iN2);
            } else {
                Object[] objArr5 = this.f327430e;
                v.k(objArr5, objArr5, 1, 0, iN2);
                Object[] objArr6 = this.f327430e;
                objArr6[0] = objArr6[objArr6.length - 1];
                v.k(objArr6, objArr6, iN + 1, iN, objArr6.length - 1);
            }
            this.f327430e[iN] = obj;
        }
        this.f327431f++;
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i16, Collection elements) {
        kotlin.jvm.internal.o.g(elements, "elements");
        int iD = d();
        if (i16 < 0 || i16 > iD) {
            throw new IndexOutOfBoundsException("index: " + i16 + ", size: " + iD);
        }
        if (elements.isEmpty()) {
            return false;
        }
        if (i16 == d()) {
            return addAll(elements);
        }
        o();
        h(d() + elements.size());
        int iN = n(this.f327429d + d());
        int iN2 = n(this.f327429d + i16);
        int size = elements.size();
        if (i16 < ((d() + 1) >> 1)) {
            int i17 = this.f327429d;
            int length = i17 - size;
            if (iN2 < i17) {
                Object[] objArr = this.f327430e;
                v.k(objArr, objArr, length, i17, objArr.length);
                if (size >= iN2) {
                    Object[] objArr2 = this.f327430e;
                    v.k(objArr2, objArr2, objArr2.length - size, 0, iN2);
                } else {
                    Object[] objArr3 = this.f327430e;
                    v.k(objArr3, objArr3, objArr3.length - size, 0, size);
                    Object[] objArr4 = this.f327430e;
                    v.k(objArr4, objArr4, 0, size, iN2);
                }
            } else if (length >= 0) {
                Object[] objArr5 = this.f327430e;
                v.k(objArr5, objArr5, length, i17, iN2);
            } else {
                Object[] objArr6 = this.f327430e;
                length += objArr6.length;
                int i18 = iN2 - i17;
                int length2 = objArr6.length - length;
                if (length2 >= i18) {
                    v.k(objArr6, objArr6, length, i17, iN2);
                } else {
                    v.k(objArr6, objArr6, length, i17, i17 + length2);
                    Object[] objArr7 = this.f327430e;
                    v.k(objArr7, objArr7, 0, this.f327429d + length2, iN2);
                }
            }
            this.f327429d = length;
            g(l(iN2 - size), elements);
        } else {
            int i19 = iN2 + size;
            if (iN2 < iN) {
                int i26 = size + iN;
                Object[] objArr8 = this.f327430e;
                if (i26 <= objArr8.length) {
                    v.k(objArr8, objArr8, i19, iN2, iN);
                } else if (i19 >= objArr8.length) {
                    v.k(objArr8, objArr8, i19 - objArr8.length, iN2, iN);
                } else {
                    int length3 = iN - (i26 - objArr8.length);
                    v.k(objArr8, objArr8, 0, length3, iN);
                    Object[] objArr9 = this.f327430e;
                    v.k(objArr9, objArr9, i19, iN2, length3);
                }
            } else {
                Object[] objArr10 = this.f327430e;
                v.k(objArr10, objArr10, size, 0, iN);
                Object[] objArr11 = this.f327430e;
                if (i19 >= objArr11.length) {
                    v.k(objArr11, objArr11, i19 - objArr11.length, iN2, objArr11.length);
                } else {
                    v.k(objArr11, objArr11, 0, objArr11.length - size, objArr11.length);
                    Object[] objArr12 = this.f327430e;
                    v.k(objArr12, objArr12, i19, iN2, objArr12.length - size);
                }
            }
            g(iN2, elements);
        }
        return true;
    }

    public final void addFirst(Object obj) {
        o();
        h(this.f327431f + 1);
        int i16 = this.f327429d;
        int iM = i16 == 0 ? z.M(this.f327430e) : i16 - 1;
        this.f327429d = iM;
        this.f327430e[iM] = obj;
        this.f327431f++;
    }

    public final void addLast(Object obj) {
        o();
        h(d() + 1);
        this.f327430e[n(this.f327429d + d())] = obj;
        this.f327431f = d() + 1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        if (!isEmpty()) {
            o();
            m(this.f327429d, n(this.f327429d + d()));
        }
        this.f327429d = 0;
        this.f327431f = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // ph5.l
    public int d() {
        return this.f327431f;
    }

    @Override // ph5.l
    public Object e(int i16) {
        int iD = d();
        if (i16 < 0 || i16 >= iD) {
            throw new IndexOutOfBoundsException("index: " + i16 + ", size: " + iD);
        }
        if (i16 == c0.h(this)) {
            return removeLast();
        }
        if (i16 == 0) {
            return removeFirst();
        }
        o();
        int iN = n(this.f327429d + i16);
        Object obj = this.f327430e[iN];
        if (i16 < (d() >> 1)) {
            int i17 = this.f327429d;
            if (iN >= i17) {
                Object[] objArr = this.f327430e;
                v.k(objArr, objArr, i17 + 1, i17, iN);
            } else {
                Object[] objArr2 = this.f327430e;
                v.k(objArr2, objArr2, 1, 0, iN);
                Object[] objArr3 = this.f327430e;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i18 = this.f327429d;
                v.k(objArr3, objArr3, i18 + 1, i18, objArr3.length - 1);
            }
            Object[] objArr4 = this.f327430e;
            int i19 = this.f327429d;
            objArr4[i19] = null;
            this.f327429d = k(i19);
        } else {
            int iN2 = n(this.f327429d + c0.h(this));
            if (iN <= iN2) {
                Object[] objArr5 = this.f327430e;
                v.k(objArr5, objArr5, iN, iN + 1, iN2 + 1);
            } else {
                Object[] objArr6 = this.f327430e;
                v.k(objArr6, objArr6, iN, iN + 1, objArr6.length);
                Object[] objArr7 = this.f327430e;
                objArr7[objArr7.length - 1] = objArr7[0];
                v.k(objArr7, objArr7, 0, 1, iN2 + 1);
            }
            this.f327430e[iN2] = null;
        }
        this.f327431f = d() - 1;
        return obj;
    }

    public final void g(int i16, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f327430e.length;
        while (i16 < length && it.hasNext()) {
            this.f327430e[i16] = it.next();
            i16++;
        }
        int i17 = this.f327429d;
        for (int i18 = 0; i18 < i17 && it.hasNext(); i18++) {
            this.f327430e[i18] = it.next();
        }
        this.f327431f = d() + collection.size();
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i16) {
        int iD = d();
        if (i16 >= 0 && i16 < iD) {
            return this.f327430e[n(this.f327429d + i16)];
        }
        throw new IndexOutOfBoundsException("index: " + i16 + ", size: " + iD);
    }

    public final void h(int i16) {
        if (i16 < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f327430e;
        if (i16 <= objArr.length) {
            return;
        }
        if (objArr == f327428g) {
            if (i16 < 10) {
                i16 = 10;
            }
            this.f327430e = new Object[i16];
            return;
        }
        int length = objArr.length;
        int i17 = length + (length >> 1);
        if (i17 - i16 < 0) {
            i17 = i16;
        }
        if (i17 - 2147483639 > 0) {
            i17 = i16 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
        }
        Object[] objArr2 = new Object[i17];
        Object[] objArr3 = this.f327430e;
        v.k(objArr3, objArr2, 0, this.f327429d, objArr3.length);
        Object[] objArr4 = this.f327430e;
        int length2 = objArr4.length;
        int i18 = this.f327429d;
        v.k(objArr4, objArr2, length2 - i18, 0, i18);
        this.f327429d = 0;
        this.f327430e = objArr2;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        int i16;
        int iN = n(this.f327429d + d());
        int length = this.f327429d;
        if (length < iN) {
            while (length < iN) {
                if (kotlin.jvm.internal.o.b(obj, this.f327430e[length])) {
                    i16 = this.f327429d;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iN) {
            return -1;
        }
        int length2 = this.f327430e.length;
        while (true) {
            if (length >= length2) {
                for (int i17 = 0; i17 < iN; i17++) {
                    if (kotlin.jvm.internal.o.b(obj, this.f327430e[i17])) {
                        length = i17 + this.f327430e.length;
                        i16 = this.f327429d;
                    }
                }
                return -1;
            }
            if (kotlin.jvm.internal.o.b(obj, this.f327430e[length])) {
                i16 = this.f327429d;
                break;
            }
            length++;
        }
        return length - i16;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return d() == 0;
    }

    public final Object j() {
        if (isEmpty()) {
            return null;
        }
        return this.f327430e[this.f327429d];
    }

    public final int k(int i16) {
        if (i16 == z.M(this.f327430e)) {
            return 0;
        }
        return i16 + 1;
    }

    public final int l(int i16) {
        return i16 < 0 ? i16 + this.f327430e.length : i16;
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        int iM;
        int i16;
        int iN = n(this.f327429d + d());
        int i17 = this.f327429d;
        if (i17 < iN) {
            iM = iN - 1;
            if (i17 <= iM) {
                while (!kotlin.jvm.internal.o.b(obj, this.f327430e[iM])) {
                    if (iM != i17) {
                        iM--;
                    }
                }
                i16 = this.f327429d;
                return iM - i16;
            }
            return -1;
        }
        if (i17 > iN) {
            int i18 = iN - 1;
            while (true) {
                if (-1 >= i18) {
                    iM = z.M(this.f327430e);
                    int i19 = this.f327429d;
                    if (i19 <= iM) {
                        while (!kotlin.jvm.internal.o.b(obj, this.f327430e[iM])) {
                            if (iM != i19) {
                                iM--;
                            }
                        }
                        i16 = this.f327429d;
                    }
                } else {
                    if (kotlin.jvm.internal.o.b(obj, this.f327430e[i18])) {
                        iM = i18 + this.f327430e.length;
                        i16 = this.f327429d;
                        break;
                    }
                    i18--;
                }
            }
            return iM - i16;
        }
        return -1;
    }

    public final void m(int i16, int i17) {
        if (i16 < i17) {
            v.s(this.f327430e, null, i16, i17);
            return;
        }
        Object[] objArr = this.f327430e;
        v.s(objArr, null, i16, objArr.length);
        v.s(this.f327430e, null, 0, i17);
    }

    public final int n(int i16) {
        Object[] objArr = this.f327430e;
        return i16 >= objArr.length ? i16 - objArr.length : i16;
    }

    public final void o() {
        ((AbstractList) this).modCount++;
    }

    public final Object p() {
        if (isEmpty()) {
            return null;
        }
        return removeFirst();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        e(iIndexOf);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection elements) {
        int iN;
        kotlin.jvm.internal.o.g(elements, "elements");
        boolean z16 = false;
        z16 = false;
        z16 = false;
        if (!isEmpty()) {
            if ((this.f327430e.length == 0) == false) {
                int iN2 = n(this.f327429d + d());
                int i16 = this.f327429d;
                if (i16 < iN2) {
                    iN = i16;
                    while (i16 < iN2) {
                        Object obj = this.f327430e[i16];
                        if (!elements.contains(obj)) {
                            this.f327430e[iN] = obj;
                            iN++;
                        } else {
                            z16 = true;
                        }
                        i16++;
                    }
                    v.s(this.f327430e, null, iN, iN2);
                } else {
                    int length = this.f327430e.length;
                    boolean z17 = false;
                    int i17 = i16;
                    while (i16 < length) {
                        Object[] objArr = this.f327430e;
                        Object obj2 = objArr[i16];
                        objArr[i16] = null;
                        if (!elements.contains(obj2)) {
                            this.f327430e[i17] = obj2;
                            i17++;
                        } else {
                            z17 = true;
                        }
                        i16++;
                    }
                    iN = n(i17);
                    for (int i18 = 0; i18 < iN2; i18++) {
                        Object[] objArr2 = this.f327430e;
                        Object obj3 = objArr2[i18];
                        objArr2[i18] = null;
                        if (!elements.contains(obj3)) {
                            this.f327430e[iN] = obj3;
                            iN = k(iN);
                        } else {
                            z17 = true;
                        }
                    }
                    z16 = z17;
                }
                if (z16) {
                    o();
                    this.f327431f = l(iN - this.f327429d);
                }
            }
        }
        return z16;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        o();
        Object[] objArr = this.f327430e;
        int i16 = this.f327429d;
        Object obj = objArr[i16];
        objArr[i16] = null;
        this.f327429d = k(i16);
        this.f327431f = d() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        o();
        int iN = n(this.f327429d + c0.h(this));
        Object[] objArr = this.f327430e;
        Object obj = objArr[iN];
        objArr[iN] = null;
        this.f327431f = d() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    public void removeRange(int i16, int i17) {
        h.f327404d.a(i16, i17, d());
        int i18 = i17 - i16;
        if (i18 == 0) {
            return;
        }
        if (i18 == d()) {
            clear();
            return;
        }
        if (i18 == 1) {
            e(i16);
            return;
        }
        o();
        if (i16 < d() - i17) {
            int iN = n(this.f327429d + (i16 - 1));
            int iN2 = n(this.f327429d + (i17 - 1));
            while (i16 > 0) {
                int i19 = iN + 1;
                int iMin = Math.min(i16, Math.min(i19, iN2 + 1));
                Object[] objArr = this.f327430e;
                int i26 = iN2 - iMin;
                int i27 = iN - iMin;
                v.k(objArr, objArr, i26 + 1, i27 + 1, i19);
                iN = l(i27);
                iN2 = l(i26);
                i16 -= iMin;
            }
            int iN3 = n(this.f327429d + i18);
            m(this.f327429d, iN3);
            this.f327429d = iN3;
        } else {
            int iN4 = n(this.f327429d + i17);
            int iN5 = n(this.f327429d + i16);
            int iD = d();
            while (true) {
                iD -= i17;
                if (iD <= 0) {
                    break;
                }
                Object[] objArr2 = this.f327430e;
                i17 = Math.min(iD, Math.min(objArr2.length - iN4, objArr2.length - iN5));
                Object[] objArr3 = this.f327430e;
                int i28 = iN4 + i17;
                v.k(objArr3, objArr3, iN5, iN4, i28);
                iN4 = n(i28);
                iN5 = n(iN5 + i17);
            }
            int iN6 = n(this.f327429d + d());
            m(l(iN6 - i18), iN6);
        }
        this.f327431f = d() - i18;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection elements) {
        int iN;
        kotlin.jvm.internal.o.g(elements, "elements");
        boolean z16 = false;
        z16 = false;
        z16 = false;
        if (!isEmpty()) {
            if ((this.f327430e.length == 0) == false) {
                int iN2 = n(this.f327429d + d());
                int i16 = this.f327429d;
                if (i16 < iN2) {
                    iN = i16;
                    while (i16 < iN2) {
                        Object obj = this.f327430e[i16];
                        if (elements.contains(obj)) {
                            this.f327430e[iN] = obj;
                            iN++;
                        } else {
                            z16 = true;
                        }
                        i16++;
                    }
                    v.s(this.f327430e, null, iN, iN2);
                } else {
                    int length = this.f327430e.length;
                    boolean z17 = false;
                    int i17 = i16;
                    while (i16 < length) {
                        Object[] objArr = this.f327430e;
                        Object obj2 = objArr[i16];
                        objArr[i16] = null;
                        if (elements.contains(obj2)) {
                            this.f327430e[i17] = obj2;
                            i17++;
                        } else {
                            z17 = true;
                        }
                        i16++;
                    }
                    iN = n(i17);
                    for (int i18 = 0; i18 < iN2; i18++) {
                        Object[] objArr2 = this.f327430e;
                        Object obj3 = objArr2[i18];
                        objArr2[i18] = null;
                        if (elements.contains(obj3)) {
                            this.f327430e[iN] = obj3;
                            iN = k(iN);
                        } else {
                            z17 = true;
                        }
                    }
                    z16 = z17;
                }
                if (z16) {
                    o();
                    this.f327431f = l(iN - this.f327429d);
                }
            }
        }
        return z16;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i16, Object obj) {
        int iD = d();
        if (i16 < 0 || i16 >= iD) {
            throw new IndexOutOfBoundsException("index: " + i16 + ", size: " + iD);
        }
        int iN = n(this.f327429d + i16);
        Object[] objArr = this.f327430e;
        Object obj2 = objArr[iN];
        objArr[iN] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return toArray(new Object[d()]);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] array) throws NegativeArraySizeException {
        kotlin.jvm.internal.o.g(array, "array");
        int length = array.length;
        int i16 = this.f327431f;
        if (length < i16) {
            Object objNewInstance = Array.newInstance(array.getClass().getComponentType(), i16);
            kotlin.jvm.internal.o.e(objNewInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
            array = (Object[]) objNewInstance;
        }
        int iN = n(this.f327429d + this.f327431f);
        int i17 = this.f327429d;
        if (i17 < iN) {
            v.o(this.f327430e, array, 0, i17, iN, 2, null);
        } else if (!isEmpty()) {
            Object[] objArr = this.f327430e;
            v.k(objArr, array, 0, this.f327429d, objArr.length);
            Object[] objArr2 = this.f327430e;
            v.k(objArr2, array, objArr2.length - this.f327429d, 0, iN);
        }
        int i18 = this.f327431f;
        if (i18 < array.length) {
            array[i18] = null;
        }
        return array;
    }

    public q() {
        this.f327430e = f327428g;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection elements) {
        kotlin.jvm.internal.o.g(elements, "elements");
        if (elements.isEmpty()) {
            return false;
        }
        o();
        h(d() + elements.size());
        g(n(this.f327429d + d()), elements);
        return true;
    }
}
