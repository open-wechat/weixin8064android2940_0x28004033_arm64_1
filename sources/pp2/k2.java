package pp2;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class k2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f329496d = 0;

    public k2(l2 l2Var, j2 j2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f329496d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f329496d;
        this.f329496d = i16 + 1;
        if (i16 == 0) {
            return dz0.b8.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
