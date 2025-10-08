package is2;

import ek1.d0;
import ek1.h0;
import ek1.v;
import ek1.z;
import java.util.Iterator;
import ss2.a3;
import ss2.c3;
import ss2.d2;
import ss2.e3;
import ss2.f2;
import ss2.g3;
import ss2.h2;
import ss2.i3;
import ss2.j2;
import ss2.k3;
import ss2.l2;
import ss2.m3;
import ss2.o2;
import ss2.o3;
import ss2.q2;
import ss2.q3;
import ss2.s2;
import ss2.u2;
import ss2.w2;
import ss2.y2;

/* loaded from: classes.dex */
public class d implements Iterator {

    /* renamed from: d */
    public int f272326d = 0;

    public d(e eVar, c cVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f272326d < 24;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f272326d;
        this.f272326d = i16 + 1;
        switch (i16) {
            case 0:
                return d0.INSTANCE;
            case 1:
                return a3.INSTANCE;
            case 2:
                return l2.INSTANCE;
            case 3:
                return k3.INSTANCE;
            case 4:
                return o2.INSTANCE;
            case 5:
                return g3.INSTANCE;
            case 6:
                return u2.INSTANCE;
            case 7:
                return i3.INSTANCE;
            case 8:
                return q3.INSTANCE;
            case 9:
                return d2.INSTANCE;
            case 10:
                return j2.INSTANCE;
            case 11:
                return y2.INSTANCE;
            case 12:
                return v.INSTANCE;
            case 13:
                return z.INSTANCE;
            case 14:
                return h0.INSTANCE;
            case 15:
                return f2.INSTANCE;
            case 16:
                return c3.INSTANCE;
            case 17:
                return e3.INSTANCE;
            case 18:
                return q2.INSTANCE;
            case 19:
                return o3.INSTANCE;
            case 20:
                return h2.INSTANCE;
            case 21:
                return m3.INSTANCE;
            case 22:
                return w2.INSTANCE;
            case 23:
                return s2.INSTANCE;
            default:
                throw new IndexOutOfBoundsException("No more elements, total count: 24");
        }
    }
}
