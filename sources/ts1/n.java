package ts1;

import java.util.Iterator;
import ss1.v;

/* loaded from: classes5.dex */
public class n implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f366775d = 0;

    public n(o oVar, m mVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f366775d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f366775d;
        this.f366775d = i16 + 1;
        if (i16 == 0) {
            return v.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
