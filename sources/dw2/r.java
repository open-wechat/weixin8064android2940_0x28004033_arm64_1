package dw2;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class r implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f216868d = 0;

    public r(s sVar, q qVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f216868d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f216868d;
        this.f216868d = i16 + 1;
        if (i16 == 0) {
            return j51.g.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
