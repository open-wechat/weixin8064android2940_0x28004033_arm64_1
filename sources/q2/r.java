package q2;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;

/* loaded from: classes12.dex */
public final class r implements List, ei5.a {

    /* renamed from: d */
    public final int f332461d;

    /* renamed from: e */
    public final int f332462e;

    /* renamed from: f */
    public final /* synthetic */ s f332463f;

    public r(s sVar, int i16, int i17) {
        this.f332463f = sVar;
        this.f332461d = i16;
        this.f332462e = i17;
    }

    @Override // java.util.List
    public void add(int i16, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public boolean addAll(int i16, Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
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

    @Override // java.util.List
    public Object get(int i16) {
        return this.f332463f.f332464d[i16 + this.f332461d];
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        int i16 = this.f332461d;
        int i17 = this.f332462e;
        if (i16 > i17) {
            return -1;
        }
        int i18 = i16;
        while (!kotlin.jvm.internal.o.b(this.f332463f.f332464d[i18], obj)) {
            if (i18 == i17) {
                return -1;
            }
            i18++;
        }
        return i18 - i16;
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return this.f332462e - this.f332461d == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        int i16 = this.f332461d;
        return new q(this.f332463f, i16, i16, this.f332462e);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        int i16 = this.f332462e;
        int i17 = this.f332461d;
        if (i17 > i16) {
            return -1;
        }
        while (!kotlin.jvm.internal.o.b(this.f332463f.f332464d[i16], obj)) {
            if (i16 == i17) {
                return -1;
            }
            i16--;
        }
        return i16 - i17;
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        int i16 = this.f332461d;
        return new q(this.f332463f, i16, i16, this.f332462e);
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
        return this.f332462e - this.f332461d;
    }

    @Override // java.util.List
    public void sort(Comparator comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public List subList(int i16, int i17) {
        int i18 = this.f332461d;
        return new r(this.f332463f, i16 + i18, i18 + i17);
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
        int i17 = this.f332461d;
        int i18 = this.f332462e;
        return new q(this.f332463f, i16 + i17, i17, i18);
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
