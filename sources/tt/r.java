package tt;

import java.util.Iterator;
import ut.q1;

/* loaded from: classes5.dex */
public class r implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f366913d = 0;

    public r(s sVar, q qVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f366913d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f366913d;
        this.f366913d = i16 + 1;
        if (i16 == 0) {
            return q1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
