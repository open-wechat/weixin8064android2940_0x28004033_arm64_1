package ss2;

import java.util.Iterator;

/* loaded from: classes.dex */
public class z implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f358752d = 0;

    public z(a0 a0Var, y yVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f358752d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f358752d;
        this.f358752d = i16 + 1;
        if (i16 == 0) {
            return q2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
