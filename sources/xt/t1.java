package xt;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class t1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f427582d = 0;

    public t1(u1 u1Var, s1 s1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f427582d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f427582d;
        this.f427582d = i16 + 1;
        if (i16 == 0) {
            return z.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
