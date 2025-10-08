package xd;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class k implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f422550d = 0;

    public k(l lVar, j jVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f422550d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f422550d;
        this.f422550d = i16 + 1;
        if (i16 == 0) {
            return u51.h0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
