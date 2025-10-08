package wt1;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class b2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f417059d = 0;

    public b2(c2 c2Var, a2 a2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f417059d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f417059d;
        this.f417059d = i16 + 1;
        if (i16 == 0) {
            return y2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
