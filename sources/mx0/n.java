package mx0;

import java.util.Iterator;
import ox0.k2;

/* loaded from: classes5.dex */
public class n implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f307464d = 0;

    public n(o oVar, m mVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f307464d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f307464d;
        this.f307464d = i16 + 1;
        if (i16 == 0) {
            return k2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
