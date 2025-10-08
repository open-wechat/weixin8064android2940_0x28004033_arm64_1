package pb0;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class t0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f326329d = 0;

    public t0(u0 u0Var, s0 s0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f326329d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f326329d;
        this.f326329d = i16 + 1;
        if (i16 == 0) {
            return i3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
