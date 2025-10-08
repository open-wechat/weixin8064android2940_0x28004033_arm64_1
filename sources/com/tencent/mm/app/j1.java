package com.tencent.mm.app;

import com.tencent.mm.accessibility.feature.AccStaticForegroundListenerProvider;
import com.tencent.mm.accessibility.feature.ScreenRecordStaticForegroundListenerProvider;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class j1 implements Iterator {

    /* renamed from: d */
    public int f50870d = 0;

    public j1(k1 k1Var, i1 i1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f50870d < 17;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f50870d;
        this.f50870d = i16 + 1;
        switch (i16) {
            case 0:
                return t74.z.INSTANCE;
            case 1:
                return ScreenRecordStaticForegroundListenerProvider.INSTANCE;
            case 2:
                return bp4.r.INSTANCE;
            case 3:
                return s90.a0.INSTANCE;
            case 4:
                return iu2.n.INSTANCE;
            case 5:
                return r24.h.INSTANCE;
            case 6:
                return AccStaticForegroundListenerProvider.INSTANCE;
            case 7:
                return o44.j.INSTANCE;
            case 8:
                return y03.k.INSTANCE;
            case 9:
                return l24.g.INSTANCE;
            case 10:
                return v73.p.INSTANCE;
            case 11:
                return do4.l.INSTANCE;
            case 12:
                return m44.o2.INSTANCE;
            case 13:
                return zb0.s1.INSTANCE;
            case 14:
                return kp3.m.INSTANCE;
            case 15:
                return vh1.c.INSTANCE;
            case 16:
                return t01.c.INSTANCE;
            default:
                throw new IndexOutOfBoundsException("No more elements, total count: 17");
        }
    }
}
