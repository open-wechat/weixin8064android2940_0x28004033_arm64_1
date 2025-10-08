package wx2;

import java.util.Iterator;
import vx2.r;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f417952d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f417952d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f417952d;
        this.f417952d = i16 + 1;
        if (i16 == 0) {
            return r.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
