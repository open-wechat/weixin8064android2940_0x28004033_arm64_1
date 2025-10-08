package t1;

import java.util.ListIterator;

/* loaded from: classes12.dex */
public final class b1 implements ListIterator, ei5.a {

    /* renamed from: d */
    public final /* synthetic */ kotlin.jvm.internal.f0 f360116d;

    /* renamed from: e */
    public final /* synthetic */ c1 f360117e;

    public b1(kotlin.jvm.internal.f0 f0Var, c1 c1Var) {
        this.f360116d = f0Var;
        this.f360117e = c1Var;
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        Object obj2 = j0.f360150a;
        throw new IllegalStateException("Cannot modify a state list through an iterator".toString());
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public boolean hasNext() {
        return this.f360116d.f292775d < this.f360117e.f360123g - 1;
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return this.f360116d.f292775d >= 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public Object next() {
        kotlin.jvm.internal.f0 f0Var = this.f360116d;
        int i16 = f0Var.f292775d + 1;
        c1 c1Var = this.f360117e;
        j0.a(i16, c1Var.f360123g);
        f0Var.f292775d = i16;
        return c1Var.get(i16);
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return this.f360116d.f292775d + 1;
    }

    @Override // java.util.ListIterator
    public Object previous() {
        kotlin.jvm.internal.f0 f0Var = this.f360116d;
        int i16 = f0Var.f292775d;
        c1 c1Var = this.f360117e;
        j0.a(i16, c1Var.f360123g);
        f0Var.f292775d = i16 - 1;
        return c1Var.get(i16);
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return this.f360116d.f292775d;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        Object obj = j0.f360150a;
        throw new IllegalStateException("Cannot modify a state list through an iterator".toString());
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        Object obj2 = j0.f360150a;
        throw new IllegalStateException("Cannot modify a state list through an iterator".toString());
    }
}
