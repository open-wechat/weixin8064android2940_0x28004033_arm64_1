package com.tencent.mm.plugin.finder.live.widget;

import wq4.hk1;
import wq4.ok1;
import wq4.wl1;
import wq4.yx2;

/* loaded from: classes3.dex */
public final class q20 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ x20 f112885a;

    /* renamed from: b */
    public final /* synthetic */ di5.a f112886b;

    public q20(x20 x20Var, di5.a aVar) {
        this.f112885a = x20Var;
        this.f112886b = aVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        yx2 yx2Var;
        yx2 yx2Var2;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        x20 x20Var = this.f112885a;
        x20Var.f113606o = false;
        int i16 = fVar.f66520a;
        di5.a aVar = this.f112886b;
        if (i16 == 0 && fVar.f66521b == 0) {
            x20Var.f113609r = (hk1) ((wl1) fVar.f66523d).getCustom(2);
            x20Var.f113610s = (ok1) ((wl1) fVar.f66523d).getCustom(1);
            ((zd2.v0) x20Var.f113594c.P0(zd2.v0.class)).W5(x20Var.f113610s);
            hk1 hk1Var = (hk1) ((wl1) fVar.f66523d).getCustom(2);
            x20Var.f113605n = (hk1Var == null || (yx2Var2 = (yx2) hk1Var.getCustom(0)) == null) ? false : yx2Var2.getBoolean(1);
            hk1 hk1Var2 = (hk1) ((wl1) fVar.f66523d).getCustom(2);
            x20Var.f113604m = (hk1Var2 == null || (yx2Var = (yx2) hk1Var2.getCustom(0)) == null) ? null : yx2Var.getString(2);
            aVar.invoke();
        } else {
            aVar.invoke();
        }
        return oh5.f0.f319900a;
    }
}
