package l60;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f296127d = 0;

    public f(g gVar, e eVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f296127d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f296127d;
        this.f296127d = i16 + 1;
        if (i16 == 0) {
            return k60.f.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
