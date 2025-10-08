package wr;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class l3 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f416616d = 0;

    public l3(m3 m3Var, k3 k3Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f416616d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f416616d;
        this.f416616d = i16 + 1;
        if (i16 == 0) {
            return x5.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
