package nt0;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class r2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f314434d = 0;

    public r2(s2 s2Var, q2 q2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f314434d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f314434d;
        this.f314434d = i16 + 1;
        if (i16 == 0) {
            return u.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
