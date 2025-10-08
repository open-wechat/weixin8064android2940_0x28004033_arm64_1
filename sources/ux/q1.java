package ux;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class q1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f376643d = 0;

    public q1(r1 r1Var, p1 p1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f376643d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f376643d;
        this.f376643d = i16 + 1;
        if (i16 == 0) {
            return r.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
