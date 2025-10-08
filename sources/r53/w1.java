package r53;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class w1 implements Iterator {

    /* renamed from: d */
    public int f342444d = 0;

    public w1(x1 x1Var, v1 v1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f342444d < 38;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f342444d;
        this.f342444d = i16 + 1;
        switch (i16) {
            case 0:
                return oz.f.INSTANCE;
            case 1:
                return ca1.b1.INSTANCE;
            case 2:
                return ca1.t2.INSTANCE;
            case 3:
                return om.e.INSTANCE;
            case 4:
                return kv0.m.INSTANCE;
            case 5:
                return com.tencent.mm.plugin.lite.logic.o2.INSTANCE;
            case 6:
                return zi.d.INSTANCE;
            case 7:
                return te1.x.INSTANCE;
            case 8:
                return px0.n.INSTANCE;
            case 9:
                return ca1.q2.INSTANCE;
            case 10:
                return com.tencent.mm.plugin.appbrand.appcache.predownload.d1.INSTANCE;
            case 11:
                return i43.t.INSTANCE;
            case 12:
                return lm.r.INSTANCE;
            case 13:
                return m62.d0.INSTANCE;
            case 14:
                return ii2.x.INSTANCE;
            case 15:
                return wm4.r1.INSTANCE;
            case 16:
                return ii2.d0.INSTANCE;
            case 17:
                return ca1.w0.INSTANCE;
            case 18:
                return t32.a2.INSTANCE;
            case 19:
                return ux.r0.INSTANCE;
            case 20:
                return com.tencent.mm.plugin.lite.logic.x.INSTANCE;
            case 21:
                return com.tencent.mm.plugin.fav.j.INSTANCE;
            case 22:
                return ca1.j1.INSTANCE;
            case 23:
                return ic1.q.INSTANCE;
            case 24:
                return ot0.c.INSTANCE;
            case 25:
                return t32.w1.INSTANCE;
            case 26:
                return fz.c.INSTANCE;
            case 27:
                return nt0.u.INSTANCE;
            case 28:
                return kc3.n.INSTANCE;
            case 29:
                return ca1.f1.INSTANCE;
            case 30:
                return ii2.b0.INSTANCE;
            case 31:
                return ca1.v1.INSTANCE;
            case 32:
                return ii2.z.INSTANCE;
            case 33:
                return ii2.f0.INSTANCE;
            case 34:
                return wz0.m.INSTANCE;
            case 35:
                return m62.z.INSTANCE;
            case 36:
                return dp3.f.INSTANCE;
            case 37:
                return lm.t.INSTANCE;
            default:
                throw new IndexOutOfBoundsException("No more elements, total count: 38");
        }
    }
}
