package ph5;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes8.dex */
public abstract class h extends b implements List {

    /* renamed from: d */
    public static final d f327404d = new d(null);

    @Override // java.util.List
    public void add(int i16, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public boolean addAll(int i16, Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        Collection other = (Collection) obj;
        kotlin.jvm.internal.o.g(other, "other");
        if (size() == other.size()) {
            Iterator it = other.iterator();
            Iterator<E> it5 = iterator();
            while (it5.hasNext()) {
                if (!kotlin.jvm.internal.o.b(it5.next(), it.next())) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        Iterator<E> it = iterator();
        int iHashCode = 1;
        while (it.hasNext()) {
            Object next = it.next();
            iHashCode = (iHashCode * 31) + (next != null ? next.hashCode() : 0);
        }
        return iHashCode;
    }

    public int indexOf(Object obj) {
        Iterator it = iterator();
        int i16 = 0;
        while (it.hasNext()) {
            if (kotlin.jvm.internal.o.b(it.next(), obj)) {
                return i16;
            }
            i16++;
        }
        return -1;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return new e(this);
    }

    public int lastIndexOf(Object obj) {
        ListIterator listIterator = listIterator(size());
        while (listIterator.hasPrevious()) {
            if (kotlin.jvm.internal.o.b(listIterator.previous(), obj)) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    public ListIterator listIterator() {
        return new f(this, 0);
    }

    @Override // java.util.List
    public Object remove(int i16) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public Object set(int i16, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public List subList(int i16, int i17) {
        return new g(this, i16, i17);
    }

    public ListIterator listIterator(int i16) {
        return new f(this, i16);
    }
}
