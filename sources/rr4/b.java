package rr4;

import java.util.Iterator;
import oc4.y;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f348864d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f348864d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f348864d;
        this.f348864d = i16 + 1;
        if (i16 == 0) {
            return y.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
