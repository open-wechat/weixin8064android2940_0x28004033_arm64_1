package t90;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class b2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f362445d = 0;

    public b2(c2 c2Var, a2 a2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f362445d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f362445d;
        this.f362445d = i16 + 1;
        if (i16 == 0) {
            return h5.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
