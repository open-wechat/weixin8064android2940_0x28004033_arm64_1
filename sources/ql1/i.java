package ql1;

import java.util.Iterator;
import t32.u0;

/* loaded from: classes5.dex */
public class i implements Iterator {

    /* renamed from: d */
    public int f337993d = 0;

    public i(j jVar, h hVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f337993d < 4;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f337993d;
        this.f337993d = i16 + 1;
        if (i16 == 0) {
            return x44.g.INSTANCE;
        }
        if (i16 == 1) {
            return u0.INSTANCE;
        }
        if (i16 == 2) {
            return gw2.g.INSTANCE;
        }
        if (i16 == 3) {
            return wj1.c.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 4");
    }
}
