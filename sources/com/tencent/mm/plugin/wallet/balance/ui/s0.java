package com.tencent.mm.plugin.wallet.balance.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.x2;
import dl.jx;

/* loaded from: classes10.dex */
public class s0 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f168483d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletBalanceManagerUI f168484e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(WalletBalanceManagerUI walletBalanceManagerUI, c1 c1Var) {
        super(false);
        this.f168484e = walletBalanceManagerUI;
        this.f168483d = c1Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        c1 c1Var = this.f168483d;
        int i16 = c1Var.f167843a;
        WalletBalanceManagerUI walletBalanceManagerUI = this.f168484e;
        if (i16 == 1) {
            Intent intent = new Intent();
            intent.putExtra("rawUrl", c1Var.f167844b);
            intent.putExtra("showShare", false);
            intent.putExtra("geta8key_username", nt0.w1.s());
            intent.putExtra(x2.f199149r, true);
            com.tencent.mm.wallet_core.ui.r1.W(walletBalanceManagerUI.getContext(), intent);
        } else if (i16 == 2) {
            StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
            String str = c1Var.f167845c;
            jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
            jxVar.f213336a = str;
            jxVar.f213337b = c1Var.f167846d;
            jxVar.f213339d = 1034;
            jxVar.f213338c = 0;
            startAppBrandUIFromOuterEvent.e();
        } else if (i16 != 3) {
            m2.j("MicroMsg.WalletBalanceManagerUI", "unknown entrance type", null);
        } else if (c1Var.f167844b.equals("wxpay://lqp/balanceQuotaState")) {
            oq4.l.j(walletBalanceManagerUI.getContext(), "wallet_ecard", ".ui.WalletECardLogoutUI", new Intent(), null);
        }
        com.tencent.mm.wallet_core.ui.r1.s0(46, 1);
    }
}
