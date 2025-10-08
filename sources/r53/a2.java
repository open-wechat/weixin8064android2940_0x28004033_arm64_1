package r53;

import java.util.Iterator;
import nt0.la;

/* loaded from: classes5.dex */
public class a2 implements Iterator {

    /* renamed from: d */
    public int f342375d = 0;

    public a2(b2 b2Var, z1 z1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f342375d < 40;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f342375d;
        this.f342375d = i16 + 1;
        switch (i16) {
            case 0:
                return qu3.r0.INSTANCE;
            case 1:
                return bv.s.INSTANCE;
            case 2:
                return a01.f.INSTANCE;
            case 3:
                return bv.l.INSTANCE;
            case 4:
                return ya0.r.INSTANCE;
            case 5:
                return a50.e1.INSTANCE;
            case 6:
                return la.INSTANCE;
            case 7:
                return x35.w.INSTANCE;
            case 8:
                return com.tencent.mm.plugin.appbrand.debugger.y0.INSTANCE;
            case 9:
                return p60.s0.INSTANCE;
            case 10:
                return px0.k.INSTANCE;
            case 11:
                return jp3.s0.INSTANCE;
            case 12:
                return bv.d.INSTANCE;
            case 13:
                return oj.l.INSTANCE;
            case 14:
                return xz0.b.INSTANCE;
            case 15:
                return te3.n.INSTANCE;
            case 16:
                return ne4.b.INSTANCE;
            case 17:
                return q53.t.INSTANCE;
            case 18:
                return uh4.j.INSTANCE;
            case 19:
                return jp3.u0.INSTANCE;
            case 20:
                return jp3.w0.INSTANCE;
            case 21:
                return me4.i.INSTANCE;
            case 22:
                return xk4.r.INSTANCE;
            case 23:
                return xr2.z.INSTANCE;
            case 24:
                return mj1.c.INSTANCE;
            case 25:
                return fe0.k.INSTANCE;
            case 26:
                return bv.p.INSTANCE;
            case 27:
                return ee3.k.INSTANCE;
            case 28:
                return vu.u.INSTANCE;
            case 29:
                return e54.a0.INSTANCE;
            case 30:
                return by2.n.INSTANCE;
            case 31:
                return q53.q.INSTANCE;
            case 32:
                return pv1.a0.INSTANCE;
            case 33:
                return ga0.p.INSTANCE;
            case 34:
                return gz0.h.INSTANCE;
            case 35:
                return t10.f.INSTANCE;
            case 36:
                return ga0.l.INSTANCE;
            case 37:
                return jp3.d.INSTANCE;
            case 38:
                return pf3.j.INSTANCE;
            case 39:
                return a50.g2.INSTANCE;
            default:
                throw new IndexOutOfBoundsException("No more elements, total count: 40");
        }
    }
}
