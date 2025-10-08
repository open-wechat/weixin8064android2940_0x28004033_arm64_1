package m44;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class q0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f302546d = 0;

    public q0(r0 r0Var, p0 p0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f302546d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f302546d;
        this.f302546d = i16 + 1;
        if (i16 == 0) {
            return r2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
