package ox;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class z implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f322814d = 0;

    public z(a0 a0Var, y yVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f322814d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f322814d;
        this.f322814d = i16 + 1;
        if (i16 == 0) {
            return ux.z0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
