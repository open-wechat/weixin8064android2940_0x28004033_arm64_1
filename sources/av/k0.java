package av;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class k0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f9442d = 0;

    public k0(l0 l0Var, j0 j0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f9442d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f9442d;
        this.f9442d = i16 + 1;
        if (i16 == 0) {
            return s.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
