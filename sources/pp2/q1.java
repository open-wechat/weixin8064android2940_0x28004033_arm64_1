package pp2;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class q1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f329550d = 0;

    public q1(r1 r1Var, p1 p1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f329550d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f329550d;
        this.f329550d = i16 + 1;
        if (i16 == 0) {
            return nd2.u0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
