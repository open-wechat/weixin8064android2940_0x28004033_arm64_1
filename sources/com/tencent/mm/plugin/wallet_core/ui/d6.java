package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;

/* loaded from: classes10.dex */
public class d6 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletOrderInfoNewUI f170206d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d6(WalletOrderInfoNewUI walletOrderInfoNewUI) {
        super(false);
        this.f170206d = walletOrderInfoNewUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        fl5.c cVar;
        fl5.c cVar2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "click card mch subscribe", null);
        WalletOrderInfoNewUI walletOrderInfoNewUI = this.f170206d;
        if (walletOrderInfoNewUI.J1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "do uncheck mch service pos", null);
            if (walletOrderInfoNewUI.S1 != null || (cVar2 = walletOrderInfoNewUI.G1) == null || cVar2.f231580r == null) {
                return;
            }
            walletOrderInfoNewUI.A1.setVisibility(0);
            walletOrderInfoNewUI.f170016y1.setVisibility(8);
            walletOrderInfoNewUI.I1 = 0;
            jf4.c cVar3 = new jf4.c(walletOrderInfoNewUI.G1.f231580r.f231586i);
            walletOrderInfoNewUI.S1 = cVar3;
            cVar3.j().s(new u5(walletOrderInfoNewUI));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "do check mch service pos", null);
        if (walletOrderInfoNewUI.R1 != null || (cVar = walletOrderInfoNewUI.G1) == null || cVar.f231580r == null) {
            return;
        }
        walletOrderInfoNewUI.A1.setVisibility(0);
        walletOrderInfoNewUI.f170016y1.setVisibility(8);
        walletOrderInfoNewUI.I1 = 1;
        jf4.a aVar = new jf4.a(walletOrderInfoNewUI.G1.f231580r.f231586i);
        walletOrderInfoNewUI.R1 = aVar;
        aVar.j().s(new t5(walletOrderInfoNewUI));
    }
}
