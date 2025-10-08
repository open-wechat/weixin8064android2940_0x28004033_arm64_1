package pq3;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class w1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f330103d = 0;

    public w1(x1 x1Var, v1 v1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f330103d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f330103d;
        this.f330103d = i16 + 1;
        if (i16 == 0) {
            return t4.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
