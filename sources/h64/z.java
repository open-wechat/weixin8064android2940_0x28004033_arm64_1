package h64;

import java.util.Iterator;

/* loaded from: classes.dex */
public class z implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f259494d = 0;

    public z(a0 a0Var, y yVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f259494d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f259494d;
        this.f259494d = i16 + 1;
        if (i16 == 0) {
            return l1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
