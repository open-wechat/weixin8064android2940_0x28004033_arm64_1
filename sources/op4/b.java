package op4;

import java.util.Iterator;
import q44.r;
import vx2.n;

/* loaded from: classes.dex */
public class b implements Iterator {

    /* renamed from: d */
    public int f321348d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f321348d < 3;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f321348d;
        this.f321348d = i16 + 1;
        if (i16 == 0) {
            return n.INSTANCE;
        }
        if (i16 == 1) {
            return ew.b.INSTANCE;
        }
        if (i16 == 2) {
            return r.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 3");
    }
}
