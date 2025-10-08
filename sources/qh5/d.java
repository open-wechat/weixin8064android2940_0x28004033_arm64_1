package qh5;

import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* loaded from: classes14.dex */
public final class d implements ListIterator, ei5.a {

    /* renamed from: d, reason: collision with root package name */
    public final e f337150d;

    /* renamed from: e, reason: collision with root package name */
    public int f337151e;

    /* renamed from: f, reason: collision with root package name */
    public int f337152f;

    /* renamed from: g, reason: collision with root package name */
    public int f337153g;

    public d(e list, int i16) {
        kotlin.jvm.internal.o.g(list, "list");
        this.f337150d = list;
        this.f337151e = i16;
        this.f337152f = -1;
        this.f337153g = ((AbstractList) list).modCount;
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        b();
        int i16 = this.f337151e;
        this.f337151e = i16 + 1;
        e eVar = this.f337150d;
        eVar.add(i16, obj);
        this.f337152f = -1;
        this.f337153g = ((AbstractList) eVar).modCount;
    }

    public final void b() {
        if (((AbstractList) this.f337150d).modCount != this.f337153g) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public boolean hasNext() {
        return this.f337151e < this.f337150d.f337156e;
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return this.f337151e > 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public Object next() {
        b();
        int i16 = this.f337151e;
        e eVar = this.f337150d;
        if (i16 >= eVar.f337156e) {
            throw new NoSuchElementException();
        }
        this.f337151e = i16 + 1;
        this.f337152f = i16;
        return eVar.f337155d[i16];
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return this.f337151e;
    }

    @Override // java.util.ListIterator
    public Object previous() {
        b();
        int i16 = this.f337151e;
        if (i16 <= 0) {
            throw new NoSuchElementException();
        }
        int i17 = i16 - 1;
        this.f337151e = i17;
        this.f337152f = i17;
        return this.f337150d.f337155d[i17];
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return this.f337151e - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        b();
        int i16 = this.f337152f;
        if (!(i16 != -1)) {
            throw new IllegalStateException("Call next() or previous() before removing element from the iterator.".toString());
        }
        e eVar = this.f337150d;
        eVar.e(i16);
        this.f337151e = this.f337152f;
        this.f337152f = -1;
        this.f337153g = ((AbstractList) eVar).modCount;
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        b();
        int i16 = this.f337152f;
        if (!(i16 != -1)) {
            throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.".toString());
        }
        this.f337150d.set(i16, obj);
    }
}
