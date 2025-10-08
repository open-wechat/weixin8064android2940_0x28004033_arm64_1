package nt0;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class t5 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f314471d = 0;

    public t5(u5 u5Var, s5 s5Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f314471d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f314471d;
        this.f314471d = i16 + 1;
        if (i16 == 0) {
            return ta.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
