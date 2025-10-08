package f60;

import java.util.Iterator;
import wb3.h0;

/* loaded from: classes5.dex */
public class r implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f226081d = 0;

    public r(s sVar, q qVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f226081d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f226081d;
        this.f226081d = i16 + 1;
        if (i16 == 0) {
            return h0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
