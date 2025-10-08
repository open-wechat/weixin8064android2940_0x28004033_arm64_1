package uz2;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class r implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f377094d = 0;

    public r(s sVar, q qVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f377094d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f377094d;
        this.f377094d = i16 + 1;
        if (i16 == 0) {
            return o0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
