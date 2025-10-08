package com.tencent.mm.modelbase;

import java.util.Iterator;
import nt0.f9;
import nt0.fc;
import nt0.ic;
import nt0.pc;
import nt0.ta;

/* loaded from: classes5.dex */
public class c0 implements Iterator {

    /* renamed from: d */
    public int f66495d = 0;

    public c0(d0 d0Var, b0 b0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f66495d < 25;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f66495d;
        this.f66495d = i16 + 1;
        switch (i16) {
            case 0:
                return x03.u.INSTANCE;
            case 1:
                return nt0.n2.INSTANCE;
            case 2:
                return pc.INSTANCE;
            case 3:
                return com.tencent.mm.modelimage.q0.INSTANCE;
            case 4:
                return yv0.b0.INSTANCE;
            case 5:
                return nx0.f0.INSTANCE;
            case 6:
                return fc.INSTANCE;
            case 7:
                return com.tencent.mm.plugin.voip.model.o1.INSTANCE;
            case 8:
                return u34.r.INSTANCE;
            case 9:
                return rz0.g.INSTANCE;
            case 10:
                return yv0.u.INSTANCE;
            case 11:
                return hp.g.INSTANCE;
            case 12:
                return fh3.s.INSTANCE;
            case 13:
                return f9.INSTANCE;
            case 14:
                return p24.h.INSTANCE;
            case 15:
                return wk4.r0.INSTANCE;
            case 16:
                return com.tencent.mm.modelstat.c0.INSTANCE;
            case 17:
                return com.tencent.mm.pluginsdk.model.p0.INSTANCE;
            case 18:
                return com.tencent.mm.pluginsdk.model.app.d0.INSTANCE;
            case 19:
                return ic.INSTANCE;
            case 20:
                return dw0.a1.INSTANCE;
            case 21:
                return aw0.f3.INSTANCE;
            case 22:
                return ta.INSTANCE;
            case 23:
                return x03.p0.INSTANCE;
            case 24:
                return ot0.h.INSTANCE;
            default:
                throw new IndexOutOfBoundsException("No more elements, total count: 25");
        }
    }
}
