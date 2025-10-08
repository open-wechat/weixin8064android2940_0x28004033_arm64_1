package r53;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class i2 implements Iterator {

    /* renamed from: d */
    public int f342400d = 0;

    public i2(j2 j2Var, h2 h2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f342400d < 3;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f342400d;
        this.f342400d = i16 + 1;
        if (i16 == 0) {
            return ug4.g.INSTANCE;
        }
        if (i16 == 1) {
            return xk4.v.INSTANCE;
        }
        if (i16 == 2) {
            return xr2.p0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 3");
    }
}
