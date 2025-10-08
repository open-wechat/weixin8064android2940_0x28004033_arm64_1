package r90;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class k implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f343485d = 0;

    public k(l lVar, j jVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f343485d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f343485d;
        this.f343485d = i16 + 1;
        if (i16 == 0) {
            return q90.f.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
