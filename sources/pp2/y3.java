package pp2;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class y3 implements Iterator {

    /* renamed from: d */
    public int f329626d = 0;

    public y3(z3 z3Var, x3 x3Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f329626d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f329626d;
        this.f329626d = i16 + 1;
        if (i16 == 0) {
            return yc2.i0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
