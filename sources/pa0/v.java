package pa0;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class v implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f326082d = 0;

    public v(w wVar, u uVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f326082d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f326082d;
        this.f326082d = i16 + 1;
        if (i16 == 0) {
            return e3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
