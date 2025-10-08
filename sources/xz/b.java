package xz;

import gz1.x;
import i20.m;
import java.util.Iterator;
import qt0.f;
import qt0.i;
import xj1.k;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d */
    public int f428451d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f428451d < 8;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f428451d;
        this.f428451d = i16 + 1;
        switch (i16) {
            case 0:
                return m.INSTANCE;
            case 1:
                return qt0.c.INSTANCE;
            case 2:
                return zt.c.INSTANCE;
            case 3:
                return i.INSTANCE;
            case 4:
                return f.INSTANCE;
            case 5:
                return ka0.f.INSTANCE;
            case 6:
                return x.INSTANCE;
            case 7:
                return k.INSTANCE;
            default:
                throw new IndexOutOfBoundsException("No more elements, total count: 8");
        }
    }
}
