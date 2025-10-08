package com.tencent.mm.plugin.report.service;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes4.dex */
public class r0 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final /* synthetic */ g0 f148973d;

    public r0(g0 g0Var) {
        this.f148973d = g0Var;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        n1Var.setHasCallbackToQueue(true);
        if (i16 == 0) {
            j1.e().j(new q0(this, ((sl3.k) n1Var).f357254g));
            return;
        }
        m2.e("MicroMsg.cLog", "NetScene failed, code=" + i17 + ", msg=" + str, null);
    }
}
