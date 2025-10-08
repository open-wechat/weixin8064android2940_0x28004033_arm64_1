package v52;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class r implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f378620d = 0;

    public r(s sVar, q qVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f378620d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f378620d;
        this.f378620d = i16 + 1;
        if (i16 == 0) {
            return n2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
