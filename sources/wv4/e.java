package wv4;

import au1.v;
import com.tencent.luggage.sdk.jsapi.component.service.b2;
import com.tencent.mars.smc.UDRKVCommReportFeatureServiceProvider;
import com.tencent.mm.plugin.appbrand.networking.l0;
import com.tencent.mm.plugin.magicbrush.y6;
import com.tencent.mm.plugin.voip.model.w1;
import com.tencent.mm.udr.y0;
import com.tencent.mm.wexnet.t;
import go3.r2;
import h21.q2;
import java.util.Iterator;
import ov.q;
import ov.u;
import u70.d3;
import up3.b0;
import uu.l;
import uu.n;
import w91.s;
import wm4.u3;

/* loaded from: classes.dex */
public class e implements Iterator {

    /* renamed from: d */
    public int f417637d = 0;

    public e(f fVar, d dVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f417637d < 43;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f417637d;
        this.f417637d = i16 + 1;
        switch (i16) {
            case 0:
                return q.INSTANCE;
            case 1:
                return b0.INSTANCE;
            case 2:
                return r2.INSTANCE;
            case 3:
                return y0.INSTANCE;
            case 4:
                return bj3.h.INSTANCE;
            case 5:
                return l.INSTANCE;
            case 6:
                return yv4.f.INSTANCE;
            case 7:
                return UDRKVCommReportFeatureServiceProvider.INSTANCE;
            case 8:
                return s.INSTANCE;
            case 9:
                return jj.f.INSTANCE;
            case 10:
                return u3.INSTANCE;
            case 11:
                return rk0.g.INSTANCE;
            case 12:
                return v.INSTANCE;
            case 13:
                return l0.INSTANCE;
            case 14:
                return jx0.g.INSTANCE;
            case 15:
                return d3.INSTANCE;
            case 16:
                return w1.INSTANCE;
            case 17:
                return mm4.f.INSTANCE;
            case 18:
                return t.INSTANCE;
            case 19:
                return y6.INSTANCE;
            case 20:
                return bw1.i.INSTANCE;
            case 21:
                return ft1.f.INSTANCE;
            case 22:
                return bj.s.INSTANCE;
            case 23:
                return h74.b0.INSTANCE;
            case 24:
                return gd2.f.INSTANCE;
            case 25:
                return ov.s.INSTANCE;
            case 26:
                return g34.h.INSTANCE;
            case 27:
                return bw4.f.INSTANCE;
            case 28:
                return com.tencent.luggage.sdk.jsapi.component.service.w1.INSTANCE;
            case 29:
                return lj.g.INSTANCE;
            case 30:
                return lc1.f.INSTANCE;
            case 31:
                return hd2.k.INSTANCE;
            case 32:
                return q2.INSTANCE;
            case 33:
                return b2.INSTANCE;
            case 34:
                return n.INSTANCE;
            case 35:
                return rf0.f.INSTANCE;
            case 36:
                return o34.s.INSTANCE;
            case 37:
                return kk2.b0.INSTANCE;
            case 38:
                return com.tencent.mm.minigame.l0.INSTANCE;
            case 39:
                return com.tencent.mm.plugin.lite.logic.q2.INSTANCE;
            case 40:
                return fy.s.INSTANCE;
            case 41:
                return v11.f.INSTANCE;
            case 42:
                return u.INSTANCE;
            default:
                throw new IndexOutOfBoundsException("No more elements, total count: 43");
        }
    }
}
