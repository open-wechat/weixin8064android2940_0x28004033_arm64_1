package vj;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class r5 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f383292d = 0;

    public r5(s5 s5Var, q5 q5Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f383292d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f383292d;
        this.f383292d = i16 + 1;
        if (i16 == 0) {
            return f74.c6.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
