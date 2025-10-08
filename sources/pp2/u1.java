package pp2;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class u1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f329588d = 0;

    public u1(v1 v1Var, t1 t1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f329588d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f329588d;
        this.f329588d = i16 + 1;
        if (i16 == 0) {
            return f12.k2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
