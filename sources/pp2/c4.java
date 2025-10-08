package pp2;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class c4 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f329418d = 0;

    public c4(d4 d4Var, b4 b4Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f329418d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f329418d;
        this.f329418d = i16 + 1;
        if (i16 == 0) {
            return yc2.k0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
