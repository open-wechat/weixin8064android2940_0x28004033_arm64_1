package s53;

import ho1.i2;
import java.util.Iterator;
import qt0.y1;

/* loaded from: classes5.dex */
public class g implements Iterator {

    /* renamed from: d */
    public int f351954d = 0;

    public g(h hVar, f fVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f351954d < 11;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f351954d;
        this.f351954d = i16 + 1;
        switch (i16) {
            case 0:
                return wy1.i.INSTANCE;
            case 1:
                return kd3.v.INSTANCE;
            case 2:
                return ds1.h.INSTANCE;
            case 3:
                return y1.INSTANCE;
            case 4:
                return bv.a0.INSTANCE;
            case 5:
                return k13.a0.INSTANCE;
            case 6:
                return om.g.INSTANCE;
            case 7:
                return sk3.d0.INSTANCE;
            case 8:
                return i2.INSTANCE;
            case 9:
                return rm4.n.INSTANCE;
            case 10:
                return c11.f.INSTANCE;
            default:
                throw new IndexOutOfBoundsException("No more elements, total count: 11");
        }
    }
}
