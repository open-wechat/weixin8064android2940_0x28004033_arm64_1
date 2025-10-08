package p60;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class d implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f324533d = 0;

    public d(e eVar, c cVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f324533d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f324533d;
        this.f324533d = i16 + 1;
        if (i16 == 0) {
            return b.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
