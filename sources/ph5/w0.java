package ph5;

import java.util.Iterator;

/* loaded from: classes12.dex */
public final class w0 implements Iterator, ei5.a {

    /* renamed from: d, reason: collision with root package name */
    public final Iterator f327450d;

    /* renamed from: e, reason: collision with root package name */
    public int f327451e;

    public w0(Iterator iterator) {
        kotlin.jvm.internal.o.g(iterator, "iterator");
        this.f327450d = iterator;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f327450d.hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f327451e;
        this.f327451e = i16 + 1;
        if (i16 >= 0) {
            return new u0(i16, this.f327450d.next());
        }
        c0.p();
        throw null;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
