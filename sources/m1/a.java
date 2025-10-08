package m1;

import java.util.ListIterator;

/* loaded from: classes12.dex */
public abstract class a implements ListIterator, ei5.a {

    /* renamed from: d, reason: collision with root package name */
    public int f301896d;

    /* renamed from: e, reason: collision with root package name */
    public int f301897e;

    public a(int i16, int i17) {
        this.f301896d = i16;
        this.f301897e = i17;
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public boolean hasNext() {
        return this.f301896d < this.f301897e;
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return this.f301896d > 0;
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return this.f301896d;
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return this.f301896d - 1;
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
