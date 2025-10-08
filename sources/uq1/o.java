package uq1;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class o implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f374822d = 0;

    public o(p pVar, n nVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f374822d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f374822d;
        this.f374822d = i16 + 1;
        if (i16 == 0) {
            return m.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
