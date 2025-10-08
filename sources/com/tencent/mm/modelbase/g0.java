package com.tencent.mm.modelbase;

import com.tencent.mm.plugin.luckymoney.model.u3;
import com.tencent.mm.ui.tools.nb;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class g0 implements Iterator {

    /* renamed from: d */
    public int f66551d = 0;

    public g0(h0 h0Var, f0 f0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f66551d < 38;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f66551d;
        this.f66551d = i16 + 1;
        switch (i16) {
            case 0:
                return u3.INSTANCE;
            case 1:
                return lv0.d0.INSTANCE;
            case 2:
                return kn3.p.INSTANCE;
            case 3:
                return com.tencent.mm.plugin.sns.model.o0.INSTANCE;
            case 4:
                return c50.o.INSTANCE;
            case 5:
                return ua3.j.INSTANCE;
            case 6:
                return mt3.j1.INSTANCE;
            case 7:
                return s90.c0.INSTANCE;
            case 8:
                return tp3.x.INSTANCE;
            case 9:
                return p60.m0.INSTANCE;
            case 10:
                return j80.q.INSTANCE;
            case 11:
                return e43.t.INSTANCE;
            case 12:
                return db0.k.INSTANCE;
            case 13:
                return jy1.i.INSTANCE;
            case 14:
                return p60.j0.INSTANCE;
            case 15:
                return a50.j2.INSTANCE;
            case 16:
                return z50.j0.INSTANCE;
            case 17:
                return nb.INSTANCE;
            case 18:
                return ia0.r1.INSTANCE;
            case 19:
                return wt1.d3.INSTANCE;
            case 20:
                return kl.n.INSTANCE;
            case 21:
                return n50.k.INSTANCE;
            case 22:
                return s90.l0.INSTANCE;
            case 23:
                return c50.u.INSTANCE;
            case 24:
                return s90.n0.INSTANCE;
            case 25:
                return ep1.m1.INSTANCE;
            case 26:
                return e54.a0.INSTANCE;
            case 27:
                return com.tencent.mm.plugin.messenger.foundation.k.INSTANCE;
            case 28:
                return es.s.INSTANCE;
            case 29:
                return pv1.y.INSTANCE;
            case 30:
                return bw0.n.INSTANCE;
            case 31:
                return ho1.o0.INSTANCE;
            case 32:
                return h90.c1.INSTANCE;
            case 33:
                return vx2.p.INSTANCE;
            case 34:
                return u00.x.INSTANCE;
            case 35:
                return gz1.v.INSTANCE;
            case 36:
                return oz.c.INSTANCE;
            case 37:
                return kp1.b.INSTANCE;
            default:
                throw new IndexOutOfBoundsException("No more elements, total count: 38");
        }
    }
}
