package com.tencent.mm.plugin.aa.ui;

import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class i7 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ j7 f68494d;

    public i7(j7 j7Var) {
        this.f68494d = j7Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        j7 j7Var = this.f68494d;
        g0Var.c(13721, 4, 12, Integer.valueOf(j7Var.f68503c.R));
        PaylistAAUI paylistAAUI = j7Var.f68503c;
        if (paylistAAUI.f68358o == null) {
            paylistAAUI.f68358o = tw4.e1.N(paylistAAUI, null, 3, R.style.i6, paylistAAUI.getString(R.string.ggc), true, true, new g7(this));
        }
        ((c30.i) ((d30.m0) bv4.n0.c(d30.m0.class))).sa(j7Var.f68501a.E, new h7(this));
    }
}
