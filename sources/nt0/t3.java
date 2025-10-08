package nt0;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class t3 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f314468d = 0;

    public t3(u3 u3Var, s3 s3Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f314468d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f314468d;
        this.f314468d = i16 + 1;
        if (i16 == 0) {
            return z1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
