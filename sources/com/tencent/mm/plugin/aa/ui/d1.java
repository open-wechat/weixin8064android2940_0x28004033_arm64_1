package com.tencent.mm.plugin.aa.ui;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class d1 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AARemittanceUI f68407d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(AARemittanceUI aARemittanceUI) {
        super(false);
        this.f68407d = aARemittanceUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        AARemittanceUI aARemittanceUI = this.f68407d;
        aARemittanceUI.f68287x = x8.F(aARemittanceUI.f68279p.getText(), 0.0d);
        if (!aARemittanceUI.f68279p.n()) {
            AARemittanceUI.Z6(aARemittanceUI, aARemittanceUI.getString(R.string.kfm));
            return;
        }
        if (aARemittanceUI.f68287x < 0.01d) {
            AARemittanceUI.Z6(aARemittanceUI, aARemittanceUI.getString(R.string.hye));
            return;
        }
        aARemittanceUI.hideWcKb();
        aARemittanceUI.H = com.tencent.mm.wallet_core.ui.b2.h(aARemittanceUI, false, null);
        long jL0 = com.tencent.mm.wallet_core.ui.r1.l0(aARemittanceUI.f68279p.getText(), "100");
        aARemittanceUI.E = jL0;
        String str = aARemittanceUI.f68288y;
        lz0.q qVar = aARemittanceUI.I.f301464c;
        String str2 = aARemittanceUI.G;
        qVar.getClass();
        ((e65.q) ((e65.q) e65.u.g(Long.valueOf(jL0), str, str2)).u(qVar).s(new r0(aARemittanceUI))).p(new n0(aARemittanceUI));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13721, 4, 11, 4);
    }
}
