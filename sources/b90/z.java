package b90;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class z implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f13172d = 0;

    public z(a0 a0Var, y yVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f13172d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f13172d;
        this.f13172d = i16 + 1;
        if (i16 == 0) {
            return q1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
