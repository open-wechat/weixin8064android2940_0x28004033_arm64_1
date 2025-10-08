package r90;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class k1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f343488d = 0;

    public k1(l1 l1Var, j1 j1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f343488d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f343488d;
        this.f343488d = i16 + 1;
        if (i16 == 0) {
            return q90.k4.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
