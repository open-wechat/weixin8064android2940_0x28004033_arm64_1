package t90;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class x1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f362613d = 0;

    public x1(y1 y1Var, w1 w1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f362613d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f362613d;
        this.f362613d = i16 + 1;
        if (i16 == 0) {
            return f5.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
