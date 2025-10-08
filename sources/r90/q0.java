package r90;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class q0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f343517d = 0;

    public q0(r0 r0Var, p0 p0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f343517d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f343517d;
        this.f343517d = i16 + 1;
        if (i16 == 0) {
            return q90.a4.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
