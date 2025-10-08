package qh5;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes14.dex */
public final class q extends ph5.n implements Serializable {

    /* renamed from: e, reason: collision with root package name */
    public static final q f337181e;

    /* renamed from: d, reason: collision with root package name */
    public final m f337182d;

    static {
        m mVar = m.f337164t;
        f337181e = new q(m.f337164t);
    }

    public q(m backing) {
        kotlin.jvm.internal.o.g(backing, "backing");
        this.f337182d = backing;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        return this.f337182d.b(obj) >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean addAll(Collection elements) {
        kotlin.jvm.internal.o.g(elements, "elements");
        this.f337182d.c();
        return super.addAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f337182d.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.f337182d.containsKey(obj);
    }

    @Override // ph5.n
    public int d() {
        return this.f337182d.f337173o;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f337182d.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        m mVar = this.f337182d;
        mVar.getClass();
        return new k(mVar);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        m mVar = this.f337182d;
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
        this.f337182d.c();
        return super.removeAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection elements) {
        kotlin.jvm.internal.o.g(elements, "elements");
        this.f337182d.c();
        return super.retainAll(elements);
    }

    public q() {
        this(new m());
    }
}
