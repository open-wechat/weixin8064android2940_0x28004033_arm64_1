package com.tencent.mm.app;

import com.tencent.mm.accessibility.feature.AccStaticForegroundListenerProvider;
import com.tencent.mm.accessibility.feature.ScreenRecordStaticForegroundListenerProvider;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class f1 implements Iterator {

    /* renamed from: d */
    public int f50735d = 0;

    public f1(g1 g1Var, e1 e1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f50735d < 29;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f50735d;
        this.f50735d = i16 + 1;
        switch (i16) {
            case 0:
                return t74.z.INSTANCE;
            case 1:
                return ScreenRecordStaticForegroundListenerProvider.INSTANCE;
            case 2:
                return bp4.r.INSTANCE;
            case 3:
                return iu2.n.INSTANCE;
            case 4:
                return AccStaticForegroundListenerProvider.INSTANCE;
            case 5:
                return ix.g.INSTANCE;
            case 6:
                return ge0.k.INSTANCE;
            case 7:
                return wt1.c.INSTANCE;
            case 8:
                return lx2.o.INSTANCE;
            case 9:
                return zb0.s1.INSTANCE;
            case 10:
                return v50.m.INSTANCE;
            case 11:
                return a40.g.INSTANCE;
            case 12:
                return kp3.m.INSTANCE;
            case 13:
                return vh1.c.INSTANCE;
            case 14:
                return e70.o.INSTANCE;
            case 15:
                return s90.a0.INSTANCE;
            case 16:
                return r24.h.INSTANCE;
            case 17:
                return yc4.a0.INSTANCE;
            case 18:
                return o44.j.INSTANCE;
            case 19:
                return com.tencent.mm.plugin.appbrand.appusage.c7.INSTANCE;
            case 20:
                return y03.k.INSTANCE;
            case 21:
                return l24.g.INSTANCE;
            case 22:
                return v73.p.INSTANCE;
            case 23:
                return b90.y0.INSTANCE;
            case 24:
                return do4.l.INSTANCE;
            case 25:
                return zr.p3.INSTANCE;
            case 26:
                return m44.o2.INSTANCE;
            case 27:
                return u00.u.INSTANCE;
            case 28:
                return t01.c.INSTANCE;
            default:
                throw new IndexOutOfBoundsException("No more elements, total count: 29");
        }
    }
}
