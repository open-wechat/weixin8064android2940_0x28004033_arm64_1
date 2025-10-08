package w80;

import java.util.Iterator;
import v80.x2;

/* loaded from: classes5.dex */
public class o1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f389751d = 0;

    public o1(p1 p1Var, n1 n1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f389751d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f389751d;
        this.f389751d = i16 + 1;
        if (i16 == 0) {
            return x2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
