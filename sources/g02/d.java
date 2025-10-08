package g02;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class d implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f234567d = 0;

    public d(e eVar, c cVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f234567d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f234567d;
        this.f234567d = i16 + 1;
        if (i16 == 0) {
            return w0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
