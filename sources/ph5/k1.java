package ph5;

import java.util.ListIterator;

/* loaded from: classes8.dex */
public final class k1 implements ListIterator, ei5.a {

    /* renamed from: d, reason: collision with root package name */
    public final ListIterator f327412d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l1 f327413e;

    public k1(l1 l1Var, int i16) {
        this.f327413e = l1Var;
        this.f327412d = l1Var.f327415e.listIterator(i0.F(l1Var, i16));
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public boolean hasNext() {
        return this.f327412d.hasPrevious();
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return this.f327412d.hasNext();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public Object next() {
        return this.f327412d.previous();
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return c0.h(this.f327413e) - this.f327412d.previousIndex();
    }

    @Override // java.util.ListIterator
    public Object previous() {
        return this.f327412d.next();
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return c0.h(this.f327413e) - this.f327412d.nextIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
