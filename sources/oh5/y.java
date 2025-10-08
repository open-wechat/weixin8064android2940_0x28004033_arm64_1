package oh5;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes8.dex */
public final class y implements Iterator, ei5.a {

    /* renamed from: d, reason: collision with root package name */
    public final long[] f319927d;

    /* renamed from: e, reason: collision with root package name */
    public int f319928e;

    public y(long[] array) {
        kotlin.jvm.internal.o.g(array, "array");
        this.f319927d = array;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f319928e < this.f319927d.length;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f319928e;
        long[] jArr = this.f319927d;
        if (i16 >= jArr.length) {
            throw new NoSuchElementException(String.valueOf(this.f319928e));
        }
        this.f319928e = i16 + 1;
        return new x(jArr[i16]);
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
