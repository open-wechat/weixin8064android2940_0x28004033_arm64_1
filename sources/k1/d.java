package k1;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.o;
import ph5.v;

/* loaded from: classes12.dex */
public final class d implements Set, ei5.a {

    /* renamed from: d */
    public int f285528d;

    /* renamed from: e */
    public Object[] f285529e = new Object[16];

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object value) {
        int iD;
        o.g(value, "value");
        if (this.f285528d > 0) {
            iD = d(value);
            if (iD >= 0) {
                return false;
            }
        } else {
            iD = -1;
        }
        int i16 = -(iD + 1);
        int i17 = this.f285528d;
        Object[] objArr = this.f285529e;
        if (i17 == objArr.length) {
            Object[] objArr2 = new Object[objArr.length * 2];
            v.k(objArr, objArr2, i16 + 1, i16, i17);
            v.o(this.f285529e, objArr2, 0, 0, i16, 6, null);
            this.f285529e = objArr2;
        } else {
            v.k(objArr, objArr, i16 + 1, i16, i17);
        }
        this.f285529e[i16] = value;
        this.f285528d++;
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        int i16 = this.f285528d;
        for (int i17 = 0; i17 < i16; i17++) {
            this.f285529e[i17] = null;
        }
        this.f285528d = 0;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean contains(Object obj) {
        return obj != null && d(obj) >= 0;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(Collection elements) {
        o.g(elements, "elements");
        Collection collection = elements;
        if (collection.isEmpty()) {
            return true;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final int d(Object obj) {
        int i16 = this.f285528d - 1;
        int iIdentityHashCode = System.identityHashCode(obj);
        int i17 = 0;
        while (i17 <= i16) {
            int i18 = (i17 + i16) >>> 1;
            Object obj2 = this.f285529e[i18];
            if (obj2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type T of androidx.compose.runtime.collection.IdentityArraySet");
            }
            int iIdentityHashCode2 = System.identityHashCode(obj2);
            if (iIdentityHashCode2 < iIdentityHashCode) {
                i17 = i18 + 1;
            } else {
                if (iIdentityHashCode2 <= iIdentityHashCode) {
                    if (obj2 == obj) {
                        return i18;
                    }
                    for (int i19 = i18 - 1; -1 < i19; i19--) {
                        Object obj3 = this.f285529e[i19];
                        if (obj3 == obj) {
                            return i19;
                        }
                        if (System.identityHashCode(obj3) != iIdentityHashCode) {
                            break;
                        }
                    }
                    int i26 = i18 + 1;
                    int i27 = this.f285528d;
                    while (true) {
                        if (i26 >= i27) {
                            i26 = this.f285528d;
                            break;
                        }
                        Object obj4 = this.f285529e[i26];
                        if (obj4 == obj) {
                            return i26;
                        }
                        if (System.identityHashCode(obj4) != iIdentityHashCode) {
                            break;
                        }
                        i26++;
                    }
                    return -(i26 + 1);
                }
                i16 = i18 - 1;
            }
        }
        return -(i17 + 1);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean isEmpty() {
        return this.f285528d == 0;
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new c(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        int iD;
        if (obj == null || (iD = d(obj)) < 0) {
            return false;
        }
        int i16 = this.f285528d;
        if (iD < i16 - 1) {
            Object[] objArr = this.f285529e;
            v.k(objArr, objArr, iD, iD + 1, i16);
        }
        int i17 = this.f285528d - 1;
        this.f285528d = i17;
        this.f285529e[i17] = null;
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f285528d;
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray() {
        return kotlin.jvm.internal.h.a(this);
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray(Object[] array) {
        o.g(array, "array");
        return kotlin.jvm.internal.h.b(this, array);
    }
}
