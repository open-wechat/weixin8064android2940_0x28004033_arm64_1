package pp2;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class a1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f329403d = 0;

    public a1(b1 b1Var, z0 z0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f329403d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f329403d;
        this.f329403d = i16 + 1;
        if (i16 == 0) {
            return v52.l1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
