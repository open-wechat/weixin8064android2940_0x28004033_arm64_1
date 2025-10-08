package s24;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class d implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f351504d = 0;

    public d(e eVar, c cVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f351504d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f351504d;
        this.f351504d = i16 + 1;
        if (i16 == 0) {
            return b.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
