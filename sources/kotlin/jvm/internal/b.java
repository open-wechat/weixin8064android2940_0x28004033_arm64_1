package kotlin.jvm.internal;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes7.dex */
public final class b implements Iterator, ei5.a {

    /* renamed from: d, reason: collision with root package name */
    public final Object[] f292768d;

    /* renamed from: e, reason: collision with root package name */
    public int f292769e;

    public b(Object[] array) {
        o.g(array, "array");
        this.f292768d = array;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f292769e < this.f292768d.length;
    }

    @Override // java.util.Iterator
    public Object next() {
        try {
            Object[] objArr = this.f292768d;
            int i16 = this.f292769e;
            this.f292769e = i16 + 1;
            return objArr[i16];
        } catch (ArrayIndexOutOfBoundsException e16) {
            this.f292769e--;
            throw new NoSuchElementException(e16.getMessage());
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
