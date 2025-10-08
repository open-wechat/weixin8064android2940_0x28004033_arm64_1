package s44;

import h64.s1;
import java.util.Iterator;

/* loaded from: classes.dex */
public class g implements Iterator {

    /* renamed from: d */
    public int f351829d = 0;

    public g(h hVar, f fVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f351829d < 9;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f351829d;
        this.f351829d = i16 + 1;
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
                return cd2.x.INSTANCE;
            case 7:
                return h64.p1.INSTANCE;
            case 8:
                return s1.INSTANCE;
            default:
                throw new IndexOutOfBoundsException("No more elements, total count: 9");
        }
    }
}
