package j1;

import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* loaded from: classes12.dex */
public final class f2 implements Iterator, ei5.a {

    /* renamed from: d, reason: collision with root package name */
    public final j4 f275602d;

    /* renamed from: e, reason: collision with root package name */
    public final int f275603e;

    /* renamed from: f, reason: collision with root package name */
    public int f275604f;

    /* renamed from: g, reason: collision with root package name */
    public final int f275605g;

    public f2(j4 table, int i16, int i17) {
        kotlin.jvm.internal.o.g(table, "table");
        this.f275602d = table;
        this.f275603e = i17;
        this.f275604f = i16;
        this.f275605g = table.f275685m;
        if (table.f275684i) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f275604f < this.f275603e;
    }

    @Override // java.util.Iterator
    public Object next() {
        j4 j4Var = this.f275602d;
        if (j4Var.f275685m != this.f275605g) {
            throw new ConcurrentModificationException();
        }
        int i16 = this.f275604f;
        this.f275604f = k4.b(j4Var.f275679d, i16) + i16;
        return new e2(this, i16);
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
