package nt0;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class r4 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f314437d = 0;

    public r4(s4 s4Var, q4 q4Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f314437d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f314437d;
        this.f314437d = i16 + 1;
        if (i16 == 0) {
            return lo.i.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
