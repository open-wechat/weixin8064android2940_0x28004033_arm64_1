package w00;

import java.util.Iterator;
import rj2.r;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f388111d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f388111d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f388111d;
        this.f388111d = i16 + 1;
        if (i16 == 0) {
            return r.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
