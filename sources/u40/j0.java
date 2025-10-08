package u40;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class j0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f369794d = 0;

    public j0(k0 k0Var, i0 i0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f369794d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f369794d;
        this.f369794d = i16 + 1;
        if (i16 == 0) {
            return p0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
