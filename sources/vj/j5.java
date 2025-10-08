package vj;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class j5 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f383122d = 0;

    public j5(k5 k5Var, i5 i5Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f383122d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f383122d;
        this.f383122d = i16 + 1;
        if (i16 == 0) {
            return pa0.s3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
