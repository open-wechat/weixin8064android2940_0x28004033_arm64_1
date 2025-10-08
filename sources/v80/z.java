package v80;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class z implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f380196d = 0;

    public z(a0 a0Var, y yVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f380196d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f380196d;
        this.f380196d = i16 + 1;
        if (i16 == 0) {
            return c2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
