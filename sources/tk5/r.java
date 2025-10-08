package tk5;

import java.util.Iterator;

/* loaded from: classes6.dex */
public final class r implements Iterator, ei5.a {

    /* renamed from: d, reason: collision with root package name */
    public final Iterator f365343d;

    public r(Object[] array) {
        kotlin.jvm.internal.o.g(array, "array");
        this.f365343d = kotlin.jvm.internal.c.a(array);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return ((kotlin.jvm.internal.b) this.f365343d).hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        return ((kotlin.jvm.internal.b) this.f365343d).next();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }
}
