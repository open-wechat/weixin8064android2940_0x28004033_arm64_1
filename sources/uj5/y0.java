package uj5;

import java.util.ListIterator;

/* loaded from: classes11.dex */
public class y0 implements ListIterator {

    /* renamed from: d */
    public final ListIterator f373540d;

    public y0(a1 a1Var, int i16) {
        this.f373540d = a1Var.f373439d.listIterator(i16);
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public boolean hasNext() {
        return this.f373540d.hasNext();
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return this.f373540d.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public Object next() {
        return (String) this.f373540d.next();
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return this.f373540d.nextIndex();
    }

    @Override // java.util.ListIterator
    public Object previous() {
        return (String) this.f373540d.previous();
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return this.f373540d.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
