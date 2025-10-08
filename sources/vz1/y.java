package vz1;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class y implements Iterator {

    /* renamed from: d */
    public int f387476d = 0;

    public y(z zVar, x xVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f387476d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f387476d;
        this.f387476d = i16 + 1;
        if (i16 == 0) {
            return g02.w0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
