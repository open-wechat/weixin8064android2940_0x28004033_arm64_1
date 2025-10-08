package vz1;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class k0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f387364d = 0;

    public k0(l0 l0Var, j0 j0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f387364d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f387364d;
        this.f387364d = i16 + 1;
        if (i16 == 0) {
            return b12.b0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
