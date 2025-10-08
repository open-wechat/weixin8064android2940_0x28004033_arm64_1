package ms4;

import java.util.Iterator;
import om.l;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d */
    public int f306531d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f306531d < 2;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f306531d;
        this.f306531d = i16 + 1;
        if (i16 == 0) {
            return ux0.g.INSTANCE;
        }
        if (i16 == 1) {
            return l.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 2");
    }
}
