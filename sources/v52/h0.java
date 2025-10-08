package v52;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class h0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f378491d = 0;

    public h0(i0 i0Var, g0 g0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f378491d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f378491d;
        this.f378491d = i16 + 1;
        if (i16 == 0) {
            return z4.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
