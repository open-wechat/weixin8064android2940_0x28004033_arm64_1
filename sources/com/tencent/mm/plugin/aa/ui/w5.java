package com.tencent.mm.plugin.aa.ui;

import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class w5 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PaylistAAUI f68651d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w5(PaylistAAUI paylistAAUI) {
        super(false);
        this.f68651d = paylistAAUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.PaylistAAUI", "click mInstantPayBtn", null);
        PaylistAAUI paylistAAUI = this.f68651d;
        long j16 = paylistAAUI.Q;
        paylistAAUI.f68357n = com.tencent.mm.wallet_core.ui.b2.h(paylistAAUI, false, null);
        double dF = x8.F(paylistAAUI.f68365v.getText().toString(), 0.0d);
        lz0.q qVar = paylistAAUI.f68354h.f301464c;
        String str = paylistAAUI.A;
        String str2 = paylistAAUI.B;
        qVar.getClass();
        ((e65.q) ((e65.q) e65.u.g(Long.valueOf(j16), str, str2)).u(qVar).s(new a6(paylistAAUI))).p(new y5(paylistAAUI));
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.c(13721, 4, 9, Integer.valueOf(paylistAAUI.R));
        g0Var.c(13723, 3, Integer.valueOf(iz0.o.i(paylistAAUI.I).size()), Integer.valueOf(paylistAAUI.M), Double.valueOf(dF * 100.0d), paylistAAUI.L);
    }
}
