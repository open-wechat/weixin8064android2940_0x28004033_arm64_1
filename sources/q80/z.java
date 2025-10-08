package q80;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class z implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f333624d = 0;

    public z(a0 a0Var, y yVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f333624d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f333624d;
        this.f333624d = i16 + 1;
        if (i16 == 0) {
            return p80.n0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
