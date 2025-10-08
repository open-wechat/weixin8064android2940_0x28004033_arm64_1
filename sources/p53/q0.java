package p53;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class q0 implements Iterator {

    /* renamed from: d */
    public int f324454d = 0;

    public q0(r0 r0Var, p0 p0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f324454d < 3;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f324454d;
        this.f324454d = i16 + 1;
        if (i16 == 0) {
            return b63.s.INSTANCE;
        }
        if (i16 == 1) {
            return b63.p.INSTANCE;
        }
        if (i16 == 2) {
            return b63.v.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 3");
    }
}
