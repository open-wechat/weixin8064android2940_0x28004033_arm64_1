package d3;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.o;

/* loaded from: classes11.dex */
public final class d implements Collection, ei5.a {

    /* renamed from: f */
    public static final c f207649f = new c(null);

    /* renamed from: d */
    public final List f207650d;

    /* renamed from: e */
    public final int f207651e;

    public d(List localeList) {
        o.g(localeList, "localeList");
        this.f207650d = localeList;
        this.f207651e = localeList.size();
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b element = (b) obj;
        o.g(element, "element");
        return this.f207650d.contains(element);
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection elements) {
        o.g(elements, "elements");
        return this.f207650d.containsAll(elements);
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            return o.b(this.f207650d, ((d) obj).f207650d);
        }
        return false;
    }

    @Override // java.util.Collection
    public int hashCode() {
        return this.f207650d.hashCode();
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return this.f207650d.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return this.f207650d.iterator();
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeIf(Predicate predicate) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f207651e;
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return h.a(this);
    }

    public String toString() {
        return "LocaleList(localeList=" + this.f207650d + ')';
    }

    @Override // java.util.Collection
    public Object[] toArray(Object[] array) {
        o.g(array, "array");
        return h.b(this, array);
    }
}
