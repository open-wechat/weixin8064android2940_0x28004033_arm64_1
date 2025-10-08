package y50;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class z implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f430008d = 0;

    public z(a0 a0Var, y yVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f430008d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f430008d;
        this.f430008d = i16 + 1;
        if (i16 == 0) {
            return x50.n0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
