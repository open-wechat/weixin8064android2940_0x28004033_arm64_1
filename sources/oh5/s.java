package oh5;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes8.dex */
public final class s implements Iterator, ei5.a {

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f319919d;

    /* renamed from: e, reason: collision with root package name */
    public int f319920e;

    public s(byte[] array) {
        kotlin.jvm.internal.o.g(array, "array");
        this.f319919d = array;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f319920e < this.f319919d.length;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f319920e;
        byte[] bArr = this.f319919d;
        if (i16 >= bArr.length) {
            throw new NoSuchElementException(String.valueOf(this.f319920e));
        }
        this.f319920e = i16 + 1;
        return new r(bArr[i16]);
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
