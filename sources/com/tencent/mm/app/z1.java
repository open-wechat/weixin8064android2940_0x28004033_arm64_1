package com.tencent.mm.app;

import com.tencent.kinda.framework.widget.tools.KindaStaticActivityLifeCycleCallbacksProvider;
import com.tencent.mm.accessibility.feature.ActivityAccCallbacksProvider;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class z1 implements Iterator {

    /* renamed from: d */
    public int f51275d = 0;

    public z1(a2 a2Var, y1 y1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f51275d < 12;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f51275d;
        this.f51275d = i16 + 1;
        switch (i16) {
            case 0:
                return com.tencent.mm.feature.performance.z2.INSTANCE;
            case 1:
                return ky2.y.INSTANCE;
            case 2:
                return com.tencent.mm.plugin.appbrand.app.e.INSTANCE;
            case 3:
                return com.tencent.mm.ui.chatting.manager.b.INSTANCE;
            case 4:
                return com.tencent.mm.plugin.appbrand.h1.INSTANCE;
            case 5:
                return jr.u.INSTANCE;
            case 6:
                return ActivityAccCallbacksProvider.INSTANCE;
            case 7:
                return KindaStaticActivityLifeCycleCallbacksProvider.INSTANCE;
            case 8:
                return com.tencent.mm.plugin.appbrand.luggage.customize.s.INSTANCE;
            case 9:
                return zr.s3.INSTANCE;
            case 10:
                return com.tencent.mm.plugin.appbrand.app.j7.INSTANCE;
            case 11:
                return zr.m3.INSTANCE;
            default:
                throw new IndexOutOfBoundsException("No more elements, total count: 12");
        }
    }
}
