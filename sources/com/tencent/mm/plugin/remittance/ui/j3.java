package com.tencent.mm.plugin.remittance.ui;

import android.view.View;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;

/* loaded from: classes10.dex */
public class j3 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RemittanceDetailUI f148452d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j3(RemittanceDetailUI remittanceDetailUI, boolean z16) {
        super(z16);
        this.f148452d = remittanceDetailUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailUI", "click reveive btn", null);
        RemittanceDetailUI remittanceDetailUI = this.f148452d;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(remittanceDetailUI.P1)) {
            com.tencent.mm.wallet_core.ui.r1.A0(remittanceDetailUI.getContext(), remittanceDetailUI.P1, null);
            return;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(27731, 9, Integer.valueOf(remittanceDetailUI.N1));
        ((d73.g) ((mq4.r) bv4.n0.c(mq4.r.class))).ma(remittanceDetailUI, 9, 4);
        pb0.a3 a3Var = (pb0.a3) bv4.n0.c(pb0.a3.class);
        a3Var.f326236t.f(remittanceDetailUI, 2, ((WalletBaseUI) remittanceDetailUI).mNetSceneMgr, new i3(this), false, 1008, true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailUI", "click reveive btn\uff0cret :%s", Boolean.FALSE);
        remittanceDetailUI.Q6();
    }
}
