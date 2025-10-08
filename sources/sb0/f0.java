package sb0;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class f0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f354302d = 0;

    public f0(g0 g0Var, e0 e0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f354302d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f354302d;
        this.f354302d = i16 + 1;
        if (i16 == 0) {
            return r2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
