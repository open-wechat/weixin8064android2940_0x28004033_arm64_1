package wt;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class n implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f416969d = 0;

    public n(o oVar, m mVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f416969d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f416969d;
        this.f416969d = i16 + 1;
        if (i16 == 0) {
            return vt.j0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
