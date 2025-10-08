package lq1;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class o implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f299272d = 0;

    public o(p pVar, n nVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f299272d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f299272d;
        this.f299272d = i16 + 1;
        if (i16 == 0) {
            return qr1.o.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
