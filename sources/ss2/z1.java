package ss2;

import java.util.Iterator;

/* loaded from: classes.dex */
public class z1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f358755d = 0;

    public z1(a2 a2Var, y1 y1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f358755d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f358755d;
        this.f358755d = i16 + 1;
        if (i16 == 0) {
            return q3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
