package qh5;

import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* loaded from: classes14.dex */
public final class b implements ListIterator, ei5.a {

    /* renamed from: d, reason: collision with root package name */
    public final c f337141d;

    /* renamed from: e, reason: collision with root package name */
    public int f337142e;

    /* renamed from: f, reason: collision with root package name */
    public int f337143f;

    /* renamed from: g, reason: collision with root package name */
    public int f337144g;

    public b(c list, int i16) {
        kotlin.jvm.internal.o.g(list, "list");
        this.f337141d = list;
        this.f337142e = i16;
        this.f337143f = -1;
        this.f337144g = ((AbstractList) list).modCount;
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        b();
        int i16 = this.f337142e;
        this.f337142e = i16 + 1;
        c cVar = this.f337141d;
        cVar.add(i16, obj);
        this.f337143f = -1;
        this.f337144g = ((AbstractList) cVar).modCount;
    }

    public final void b() {
        if (((AbstractList) this.f337141d.f337149h).modCount != this.f337144g) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public boolean hasNext() {
        return this.f337142e < this.f337141d.f337147f;
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return this.f337142e > 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public Object next() {
        b();
        int i16 = this.f337142e;
        c cVar = this.f337141d;
        if (i16 >= cVar.f337147f) {
            throw new NoSuchElementException();
        }
        this.f337142e = i16 + 1;
        this.f337143f = i16;
        return cVar.f337145d[cVar.f337146e + i16];
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return this.f337142e;
    }

    @Override // java.util.ListIterator
    public Object previous() {
        b();
        int i16 = this.f337142e;
        if (i16 <= 0) {
            throw new NoSuchElementException();
        }
        int i17 = i16 - 1;
        this.f337142e = i17;
        this.f337143f = i17;
        c cVar = this.f337141d;
        return cVar.f337145d[cVar.f337146e + i17];
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return this.f337142e - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        b();
        int i16 = this.f337143f;
        if (!(i16 != -1)) {
            throw new IllegalStateException("Call next() or previous() before removing element from the iterator.".toString());
        }
        c cVar = this.f337141d;
        cVar.e(i16);
        this.f337142e = this.f337143f;
        this.f337143f = -1;
        this.f337144g = ((AbstractList) cVar).modCount;
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        b();
        int i16 = this.f337143f;
        if (!(i16 != -1)) {
            throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.".toString());
        }
        this.f337141d.set(i16, obj);
    }
}
