package r53;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class q2 implements Iterator {

    /* renamed from: d */
    public int f342429d = 0;

    public q2(r2 r2Var, p2 p2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f342429d < 2;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f342429d;
        this.f342429d = i16 + 1;
        if (i16 == 0) {
            return kd3.e.INSTANCE;
        }
        if (i16 == 1) {
            return k42.b0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 2");
    }
}
