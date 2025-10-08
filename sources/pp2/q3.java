package pp2;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class q3 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f329553d = 0;

    public q3(r3 r3Var, p3 p3Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f329553d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f329553d;
        this.f329553d = i16 + 1;
        if (i16 == 0) {
            return xe2.g.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
