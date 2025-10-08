package nt0;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class j6 implements Iterator {

    /* renamed from: d */
    public int f314289d = 0;

    public j6(k6 k6Var, i6 i6Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f314289d < 46;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f314289d;
        this.f314289d = i16 + 1;
        switch (i16) {
            case 0:
                return v73.v.INSTANCE;
            case 1:
                return fq3.j0.INSTANCE;
            case 2:
                return fq3.z.INSTANCE;
            case 3:
                return com.tencent.mm.feature.app.extension.m0.INSTANCE;
            case 4:
                return sk3.a0.INSTANCE;
            case 5:
                return e43.r.INSTANCE;
            case 6:
                return dl4.t.INSTANCE;
            case 7:
                return zr.y5.INSTANCE;
            case 8:
                return y03.m.INSTANCE;
            case 9:
                return ut.w2.INSTANCE;
            case 10:
                return wy2.z.INSTANCE;
            case 11:
                return bp4.n.INSTANCE;
            case 12:
                return my2.q.INSTANCE;
            case 13:
                return zt.j0.INSTANCE;
            case 14:
                return e43.o.INSTANCE;
            case 15:
                return wy2.x.INSTANCE;
            case 16:
                return ut.z1.INSTANCE;
            case 17:
                return com.tencent.mm.plugin.exdevice.model.c.INSTANCE;
            case 18:
                return hm1.l.INSTANCE;
            case 19:
                return rb0.c0.INSTANCE;
            case 20:
                return zb0.i2.INSTANCE;
            case 21:
                return cp1.f.INSTANCE;
            case 22:
                return eu1.j.INSTANCE;
            case 23:
                return com.tencent.mm.plugin.appbrand.appcache.l9.INSTANCE;
            case 24:
                return wy2.b0.INSTANCE;
            case 25:
                return com.tencent.mm.plugin.appbrand.appusage.c7.INSTANCE;
            case 26:
                return jp3.l0.INSTANCE;
            case 27:
                return fq3.w.INSTANCE;
            case 28:
                return lm.c.INSTANCE;
            case 29:
                return jp3.b.INSTANCE;
            case 30:
                return hy2.s0.INSTANCE;
            case 31:
                return k13.c0.INSTANCE;
            case 32:
                return ld3.x.INSTANCE;
            case 33:
                return com.tencent.mm.plugin.subapp.jdbiz.m.INSTANCE;
            case 34:
                return eu1.b.INSTANCE;
            case 35:
                return pb0.o1.INSTANCE;
            case 36:
                return av2.m0.INSTANCE;
            case 37:
                return uw3.j.INSTANCE;
            case 38:
                return eu1.g.INSTANCE;
            case 39:
                return ut.c2.INSTANCE;
            case 40:
                return st0.o0.INSTANCE;
            case 41:
                return u75.x0.INSTANCE;
            case 42:
                return sw.b.INSTANCE;
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                return m44.l1.INSTANCE;
            case 44:
                return hm1.a0.INSTANCE;
            case 45:
                return xk4.x.INSTANCE;
            default:
                throw new IndexOutOfBoundsException("No more elements, total count: 46");
        }
    }
}
