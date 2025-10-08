package ph5;

import java.util.ListIterator;

/* loaded from: classes8.dex */
public final class i1 implements ListIterator, ei5.a {

    /* renamed from: d, reason: collision with root package name */
    public final ListIterator f327408d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j1 f327409e;

    public i1(j1 j1Var, int i16) {
        this.f327409e = j1Var;
        this.f327408d = j1Var.f327410d.listIterator(i0.F(j1Var, i16));
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        ListIterator listIterator = this.f327408d;
        listIterator.add(obj);
        listIterator.previous();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public boolean hasNext() {
        return this.f327408d.hasPrevious();
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return this.f327408d.hasNext();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public Object next() {
        return this.f327408d.previous();
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return c0.h(this.f327409e) - this.f327408d.previousIndex();
    }

    @Override // java.util.ListIterator
    public Object previous() {
        return this.f327408d.next();
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return c0.h(this.f327409e) - this.f327408d.nextIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        this.f327408d.remove();
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        this.f327408d.set(obj);
    }
}
