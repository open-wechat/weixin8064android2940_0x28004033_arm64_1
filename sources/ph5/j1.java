package ph5;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes8.dex */
public final class j1 extends l {

    /* renamed from: d */
    public final List f327410d;

    public j1(List delegate) {
        kotlin.jvm.internal.o.g(delegate, "delegate");
        this.f327410d = delegate;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i16, Object obj) {
        this.f327410d.add(i0.F(this, i16), obj);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.f327410d.clear();
    }

    @Override // ph5.l
    public int d() {
        return this.f327410d.size();
    }

    @Override // ph5.l
    public Object e(int i16) {
        return this.f327410d.remove(i0.E(this, i16));
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i16) {
        return this.f327410d.get(i0.E(this, i16));
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return new i1(this, 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator() {
        return new i1(this, 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i16, Object obj) {
        return this.f327410d.set(i0.E(this, i16), obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator(int i16) {
        return new i1(this, i16);
    }
}
