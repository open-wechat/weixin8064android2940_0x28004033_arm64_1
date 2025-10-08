package s44;

import h64.s1;
import java.util.Iterator;

/* loaded from: classes.dex */
public class k implements Iterator {

    /* renamed from: d */
    public int f351835d = 0;

    public k(l lVar, j jVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f351835d < 12;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f351835d;
        this.f351835d = i16 + 1;
        switch (i16) {
            case 0:
                return h64.p0.INSTANCE;
            case 1:
                return va3.x.INSTANCE;
            case 2:
                return h64.l1.INSTANCE;
            case 3:
                return h64.y0.INSTANCE;
            case 4:
                return h64.m0.INSTANCE;
            case 5:
                return h64.s0.INSTANCE;
            case 6:
                return cd2.l0.INSTANCE;
            case 7:
                return cd2.x.INSTANCE;
            case 8:
                return h64.p1.INSTANCE;
            case 9:
                return s1.INSTANCE;
            case 10:
                return va3.m0.INSTANCE;
            case 11:
                return cd2.p0.INSTANCE;
            default:
                throw new IndexOutOfBoundsException("No more elements, total count: 12");
        }
    }
}
