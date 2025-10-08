package o2;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.function.Predicate;

/* loaded from: classes11.dex */
public final class k2 implements Collection, ei5.a {

    /* renamed from: d, reason: collision with root package name */
    public final Set f316003d;

    public k2(Set set, int i16, kotlin.jvm.internal.i iVar) {
        set = (i16 & 1) != 0 ? new LinkedHashSet() : set;
        kotlin.jvm.internal.o.g(set, "set");
        this.f316003d = set;
    }

    @Override // java.util.Collection
    public boolean add(Object obj) {
        return this.f316003d.add(obj);
    }

    @Override // java.util.Collection
    public boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final void clear() {
        this.f316003d.clear();
    }

    @Override // java.util.Collection
    public boolean contains(Object obj) {
        return this.f316003d.contains(obj);
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection elements) {
        kotlin.jvm.internal.o.g(elements, "elements");
        return this.f316003d.containsAll(elements);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return this.f316003d.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return this.f316003d.iterator();
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        return this.f316003d.remove(obj);
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection slotIds) {
        kotlin.jvm.internal.o.g(slotIds, "slotIds");
        return this.f316003d.remove(slotIds);
    }

    @Override // java.util.Collection
    public boolean removeIf(Predicate predicate) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection slotIds) {
        kotlin.jvm.internal.o.g(slotIds, "slotIds");
        return this.f316003d.retainAll(slotIds);
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f316003d.size();
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return kotlin.jvm.internal.h.a(this);
    }

    @Override // java.util.Collection
    public Object[] toArray(Object[] array) {
        kotlin.jvm.internal.o.g(array, "array");
        return kotlin.jvm.internal.h.b(this, array);
    }
}
