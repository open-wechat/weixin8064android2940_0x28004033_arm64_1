package v40;

import java.util.Iterator;
import u40.n0;

/* loaded from: classes5.dex */
public class o implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f378209d = 0;

    public o(p pVar, n nVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f378209d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f378209d;
        this.f378209d = i16 + 1;
        if (i16 == 0) {
            return n0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
