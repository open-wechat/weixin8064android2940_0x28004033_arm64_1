package pp2;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class e1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f329425d = 0;

    public e1(f1 f1Var, d1 d1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f329425d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f329425d;
        this.f329425d = i16 + 1;
        if (i16 == 0) {
            return f12.u1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
