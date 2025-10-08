package t90;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class r0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f362571d = 0;

    public r0(s0 s0Var, q0 q0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f362571d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f362571d;
        this.f362571d = i16 + 1;
        if (i16 == 0) {
            return o4.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
