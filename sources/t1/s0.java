package t1;

import java.util.ConcurrentModificationException;
import java.util.ListIterator;

/* loaded from: classes12.dex */
public final class s0 implements ListIterator, ei5.a {

    /* renamed from: d, reason: collision with root package name */
    public final i0 f360195d;

    /* renamed from: e, reason: collision with root package name */
    public int f360196e;

    /* renamed from: f, reason: collision with root package name */
    public int f360197f;

    public s0(i0 list, int i16) {
        kotlin.jvm.internal.o.g(list, "list");
        this.f360195d = list;
        this.f360196e = i16 - 1;
        this.f360197f = list.h();
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        b();
        int i16 = this.f360196e + 1;
        i0 i0Var = this.f360195d;
        i0Var.add(i16, obj);
        this.f360196e++;
        this.f360197f = i0Var.h();
    }

    public final void b() {
        if (this.f360195d.h() != this.f360197f) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public boolean hasNext() {
        return this.f360196e < this.f360195d.size() - 1;
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return this.f360196e >= 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public Object next() {
        b();
        int i16 = this.f360196e + 1;
        i0 i0Var = this.f360195d;
        j0.a(i16, i0Var.size());
        Object obj = i0Var.get(i16);
        this.f360196e = i16;
        return obj;
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return this.f360196e + 1;
    }

    @Override // java.util.ListIterator
    public Object previous() {
        b();
        int i16 = this.f360196e;
        i0 i0Var = this.f360195d;
        j0.a(i16, i0Var.size());
        this.f360196e--;
        return i0Var.get(this.f360196e);
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return this.f360196e;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        b();
        int i16 = this.f360196e;
        i0 i0Var = this.f360195d;
        i0Var.remove(i16);
        this.f360196e--;
        this.f360197f = i0Var.h();
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        b();
        int i16 = this.f360196e;
        i0 i0Var = this.f360195d;
        i0Var.set(i16, obj);
        this.f360197f = i0Var.h();
    }
}
