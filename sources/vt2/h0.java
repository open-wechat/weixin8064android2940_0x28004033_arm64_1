package vt2;

import java.util.Iterator;
import rv2.z3;

/* loaded from: classes5.dex */
public class h0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f386080d = 0;

    public h0(i0 i0Var, g0 g0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f386080d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f386080d;
        this.f386080d = i16 + 1;
        if (i16 == 0) {
            return z3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
