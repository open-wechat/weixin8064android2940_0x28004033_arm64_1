package x34;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class l implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f419877d = 0;

    public l(m mVar, k kVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f419877d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f419877d;
        this.f419877d = i16 + 1;
        if (i16 == 0) {
            return i0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
