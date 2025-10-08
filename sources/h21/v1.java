package h21;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class v1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f258390d = 0;

    public v1(w1 w1Var, u1 u1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f258390d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f258390d;
        this.f258390d = i16 + 1;
        if (i16 == 0) {
            return o3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
