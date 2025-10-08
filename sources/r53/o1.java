package r53;

import java.util.Iterator;

/* loaded from: classes.dex */
public class o1 implements Iterator {

    /* renamed from: d */
    public int f342420d = 0;

    public o1(p1 p1Var, n1 n1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f342420d < 6;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f342420d;
        this.f342420d = i16 + 1;
        if (i16 == 0) {
            return q44.r.INSTANCE;
        }
        if (i16 == 1) {
            return yv0.s.INSTANCE;
        }
        if (i16 == 2) {
            return u70.o0.INSTANCE;
        }
        if (i16 == 3) {
            return vx2.n.INSTANCE;
        }
        if (i16 == 4) {
            return sz2.n.INSTANCE;
        }
        if (i16 == 5) {
            return l05.b.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 6");
    }
}
