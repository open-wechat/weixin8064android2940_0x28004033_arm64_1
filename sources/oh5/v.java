package oh5;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes8.dex */
public final class v implements Iterator, ei5.a {

    /* renamed from: d, reason: collision with root package name */
    public final int[] f319923d;

    /* renamed from: e, reason: collision with root package name */
    public int f319924e;

    public v(int[] array) {
        kotlin.jvm.internal.o.g(array, "array");
        this.f319923d = array;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f319924e < this.f319923d.length;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f319924e;
        int[] iArr = this.f319923d;
        if (i16 >= iArr.length) {
            throw new NoSuchElementException(String.valueOf(this.f319924e));
        }
        this.f319924e = i16 + 1;
        return new u(iArr[i16]);
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
