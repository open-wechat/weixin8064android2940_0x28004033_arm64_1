package dz0;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class o implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f217300d = 0;

    public o(p pVar, n nVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f217300d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f217300d;
        this.f217300d = i16 + 1;
        if (i16 == 0) {
            return b7.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
