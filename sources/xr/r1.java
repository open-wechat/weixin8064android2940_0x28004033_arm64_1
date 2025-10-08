package xr;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class r1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f427167d = 0;

    public r1(s1 s1Var, q1 q1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f427167d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f427167d;
        this.f427167d = i16 + 1;
        if (i16 == 0) {
            return z1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
