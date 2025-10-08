package q90;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class o2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f333807d = 0;

    public o2(p2 p2Var, n2 n2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f333807d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f333807d;
        this.f333807d = i16 + 1;
        if (i16 == 0) {
            return s4.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
