package r;

import java.util.Iterator;

/* loaded from: classes15.dex */
public class d implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f341265d = 0;

    public d(e eVar, c cVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f341265d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f341265d;
        this.f341265d = i16 + 1;
        if (i16 == 0) {
            return h.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
