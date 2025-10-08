package oh5;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes8.dex */
public final class c0 implements Iterator, ei5.a {

    /* renamed from: d, reason: collision with root package name */
    public final short[] f319892d;

    /* renamed from: e, reason: collision with root package name */
    public int f319893e;

    public c0(short[] array) {
        kotlin.jvm.internal.o.g(array, "array");
        this.f319892d = array;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f319893e < this.f319892d.length;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f319893e;
        short[] sArr = this.f319892d;
        if (i16 >= sArr.length) {
            throw new NoSuchElementException(String.valueOf(this.f319893e));
        }
        this.f319893e = i16 + 1;
        return new b0(sArr[i16]);
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
