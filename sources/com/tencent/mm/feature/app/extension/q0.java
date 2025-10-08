package com.tencent.mm.feature.app.extension;

import com.tencent.mm.sdk.platformtools.m2;
import dv0.r1;
import dv0.t1;
import rg0.j1;

/* loaded from: classes7.dex */
public class q0 implements sg0.w {
    @Override // sg0.w
    public void onNetworkChange(int i16) {
        if ((i16 == 4 || i16 == 6) && j1.a() && j1.b().f345558p && !rg0.m.s()) {
            m2.j("MicroMsg.LegacyWorkProfileAsyncService", "dkmsg Network connected , try send msg.", null);
            r1 r1Var = r1.f216407d;
            t1 t1Var = new t1();
            t1Var.f216441l = r1Var;
            t1Var.a().a();
        }
    }
}
