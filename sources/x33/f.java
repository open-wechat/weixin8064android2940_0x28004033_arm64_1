package x33;

import bj.s;
import java.util.Iterator;
import kk2.b0;
import ov.q;
import ov.u;
import uu.l;
import uu.n;

/* loaded from: classes.dex */
public class f implements Iterator {

    /* renamed from: d */
    public int f419849d = 0;

    public f(g gVar, e eVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f419849d < 15;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f419849d;
        this.f419849d = i16 + 1;
        switch (i16) {
            case 0:
                return q.INSTANCE;
            case 1:
                return ft1.f.INSTANCE;
            case 2:
                return s.INSTANCE;
            case 3:
                return ov.s.INSTANCE;
            case 4:
                return g34.h.INSTANCE;
            case 5:
                return l.INSTANCE;
            case 6:
                return lj.g.INSTANCE;
            case 7:
                return w91.s.INSTANCE;
            case 8:
                return rk0.g.INSTANCE;
            case 9:
                return n.INSTANCE;
            case 10:
                return o34.s.INSTANCE;
            case 11:
                return b0.INSTANCE;
            case 12:
                return mm4.f.INSTANCE;
            case 13:
                return fy.s.INSTANCE;
            case 14:
                return u.INSTANCE;
            default:
                throw new IndexOutOfBoundsException("No more elements, total count: 15");
        }
    }
}
