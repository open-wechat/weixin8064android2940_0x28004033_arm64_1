package rw;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class o implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f350246d = 0;

    public o(p pVar, n nVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f350246d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f350246d;
        this.f350246d = i16 + 1;
        if (i16 == 0) {
            return tw.h.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
