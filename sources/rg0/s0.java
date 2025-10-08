package rg0;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.plugin.appbrand.jsapi.a9;
import com.tencent.mm.plugin.magicbrush.c5;
import com.tencent.qqmusic.mediaplayer.PlayerException;
import d80.t2;
import java.util.Iterator;
import oh3.e3;

/* loaded from: classes5.dex */
public class s0 implements Iterator {

    /* renamed from: d */
    public int f345575d = 0;

    public s0(t0 t0Var, r0 r0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f345575d < 75;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f345575d;
        this.f345575d = i16 + 1;
        switch (i16) {
            case 0:
                return e3.INSTANCE;
            case 1:
                return f10.k.INSTANCE;
            case 2:
                return fu.c.INSTANCE;
            case 3:
                return bc0.f.INSTANCE;
            case 4:
                return pr.c.INSTANCE;
            case 5:
                return do4.o.INSTANCE;
            case 6:
                return st0.c0.INSTANCE;
            case 7:
                return i43.o.INSTANCE;
            case 8:
                return jw.e.INSTANCE;
            case 9:
                return rm4.k.INSTANCE;
            case 10:
                return com.tencent.mm.udr.h0.INSTANCE;
            case 11:
                return p40.g.INSTANCE;
            case 12:
                return kn3.t.INSTANCE;
            case 13:
                return v73.t.INSTANCE;
            case 14:
                return i20.k.INSTANCE;
            case 15:
                return ex.h.INSTANCE;
            case 16:
                return bp4.v.INSTANCE;
            case 17:
                return pv1.k.INSTANCE;
            case 18:
                return st.d.INSTANCE;
            case 19:
                return zt.a0.INSTANCE;
            case 20:
                return ix.e.INSTANCE;
            case 21:
                return td3.g.INSTANCE;
            case 22:
                return tu2.g.INSTANCE;
            case 23:
                return t53.w.INSTANCE;
            case 24:
                return es.p.INSTANCE;
            case 25:
                return us1.k.INSTANCE;
            case 26:
                return bv.x.INSTANCE;
            case 27:
                return mz2.h.INSTANCE;
            case 28:
                return fq3.f0.INSTANCE;
            case 29:
                return wy1.e.INSTANCE;
            case 30:
                return t2.INSTANCE;
            case 31:
                return ex2.g.INSTANCE;
            case 32:
                return c5.INSTANCE;
            case 33:
                return j40.j.INSTANCE;
            case 34:
                return fm4.m.INSTANCE;
            case 35:
                return by2.k.INSTANCE;
            case 36:
                return z70.q.INSTANCE;
            case 37:
                return z50.x.INSTANCE;
            case 38:
                return k50.g.INSTANCE;
            case 39:
                return a30.g.INSTANCE;
            case 40:
                return zb0.p1.INSTANCE;
            case 41:
                return te3.k.INSTANCE;
            case 42:
                return sk3.x.INSTANCE;
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                return p60.b.INSTANCE;
            case 44:
                return k13.y.INSTANCE;
            case 45:
                return da0.f.INSTANCE;
            case 46:
                return e01.g.INSTANCE;
            case 47:
                return f12.c.INSTANCE;
            case 48:
                return ia0.r1.INSTANCE;
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                return kd3.t.INSTANCE;
            case 50:
                return bp3.g.INSTANCE;
            case 51:
                return kt.h.INSTANCE;
            case 52:
                return com.tencent.mm.feature.emoji.y.INSTANCE;
            case 53:
                return v10.k.INSTANCE;
            case 54:
                return k02.g.INSTANCE;
            case 55:
                return hm1.i.INSTANCE;
            case 56:
                return ld3.p.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.pay.s1.CTRL_INDEX /* 57 */:
                return ev2.s.INSTANCE;
            case 58:
                return m30.g.INSTANCE;
            case a9.CTRL_INDEX /* 59 */:
                return ec.p.INSTANCE;
            case 60:
                return zt.v.INSTANCE;
            case PlayerException.EXCEPTION_TYPE_INITLIB /* 61 */:
                return k73.g.INSTANCE;
            case 62:
                return kc3.l.INSTANCE;
            case 63:
                return bo1.d.INSTANCE;
            case 64:
                return bw0.l.INSTANCE;
            case 65:
                return gz0.f.INSTANCE;
            case 66:
                return pb0.h2.INSTANCE;
            case 67:
                return wy2.v.INSTANCE;
            case 68:
                return qt0.e1.INSTANCE;
            case 69:
                return x40.g.INSTANCE;
            case 70:
                return av2.f0.INSTANCE;
            case 71:
                return pf3.m.INSTANCE;
            case 72:
                return v50.j.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.share.h.CTRL_INDEX /* 73 */:
                return wz0.j.INSTANCE;
            case 74:
                return tu0.g.INSTANCE;
            default:
                throw new IndexOutOfBoundsException("No more elements, total count: 75");
        }
    }
}
