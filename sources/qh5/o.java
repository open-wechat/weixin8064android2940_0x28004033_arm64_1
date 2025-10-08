package qh5;

import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes14.dex */
public final class o extends ph5.n {

    /* renamed from: d, reason: collision with root package name */
    public final m f337179d;

    public o(m backing) {
        kotlin.jvm.internal.o.g(backing, "backing");
        this.f337179d = backing;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean addAll(Collection elements) {
        kotlin.jvm.internal.o.g(elements, "elements");
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f337179d.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.f337179d.containsKey(obj);
    }

    @Override // ph5.n
    public int d() {
        return this.f337179d.f337173o;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f337179d.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        m mVar = this.f337179d;
        mVar.getClass();
        return new k(mVar);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        m mVar = this.f337179d;
        mVar.c();
        int iH = mVar.h(obj);
        if (iH < 0) {
            return false;
        }
        mVar.k(iH);
        return true;
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection elements) {
        kotlin.jvm.internal.o.g(elements, "elements");
        this.f337179d.c();
        return super.removeAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection elements) {
        kotlin.jvm.internal.o.g(elements, "elements");
        this.f337179d.c();
        return super.retainAll(elements);
    }
}
