package bv;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class a1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f18167d = 0;

    public a1(b1 b1Var, z0 z0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f18167d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f18167d;
        this.f18167d = i16 + 1;
        if (i16 == 0) {
            return a0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
