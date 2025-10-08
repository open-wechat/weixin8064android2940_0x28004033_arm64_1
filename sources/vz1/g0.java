package vz1;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class g0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f387333d = 0;

    public g0(h0 h0Var, f0 f0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f387333d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f387333d;
        this.f387333d = i16 + 1;
        if (i16 == 0) {
            return s02.j.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
