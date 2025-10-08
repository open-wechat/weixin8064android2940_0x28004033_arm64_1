package ue;

import java.util.ListIterator;

/* loaded from: classes8.dex */
public abstract class g implements ListIterator, ei5.a {

    /* renamed from: d, reason: collision with root package name */
    public final ListIterator f372518d;

    public g(ListIterator target) {
        kotlin.jvm.internal.o.g(target, "target");
        this.f372518d = target;
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public boolean hasNext() {
        return this.f372518d.hasNext();
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return this.f372518d.hasPrevious();
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return this.f372518d.nextIndex();
    }

    @Override // java.util.ListIterator
    public Object previous() {
        return this.f372518d.previous();
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return this.f372518d.previousIndex();
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
