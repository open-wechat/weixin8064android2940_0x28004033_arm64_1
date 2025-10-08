package ol1;

import a54.i0;
import ep1.f2;
import java.util.Iterator;
import u75.r6;

/* loaded from: classes5.dex */
public class q implements Iterator {

    /* renamed from: d */
    public int f320444d = 0;

    public q(r rVar, p pVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f320444d < 14;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f320444d;
        this.f320444d = i16 + 1;
        switch (i16) {
            case 0:
                return r6.INSTANCE;
            case 1:
                return z83.g.INSTANCE;
            case 2:
                return pf2.i.INSTANCE;
            case 3:
                return f2.INSTANCE;
            case 4:
                return pf2.c.INSTANCE;
            case 5:
                return wj1.g.INSTANCE;
            case 6:
                return bv.h.INSTANCE;
            case 7:
                return oj.q.INSTANCE;
            case 8:
                return com.tencent.mm.plugin.lite.h.INSTANCE;
            case 9:
                return pf2.l.INSTANCE;
            case 10:
                return i0.INSTANCE;
            case 11:
                return pf2.f.INSTANCE;
            case 12:
                return lw2.p.INSTANCE;
            case 13:
                return qf2.c.INSTANCE;
            default:
                throw new IndexOutOfBoundsException("No more elements, total count: 14");
        }
    }
}
