package i90;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class l implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f268525d = 0;

    public l(m mVar, k kVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f268525d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f268525d;
        this.f268525d = i16 + 1;
        if (i16 == 0) {
            return up3.v.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
