package com.tencent.mm.plugin.wallet.balance.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.wallet.balance.model.lqt.b3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class p0 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ WalletBalanceManagerUI f168473d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(WalletBalanceManagerUI walletBalanceManagerUI) {
        super(false);
        this.f168473d = walletBalanceManagerUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        m2.j("MicroMsg.WalletBalanceManagerUI", "click action entry", null);
        WalletBalanceManagerUI walletBalanceManagerUI = this.f168473d;
        rf4.s sVar = walletBalanceManagerUI.f167787s;
        int i16 = sVar.f345113b;
        if (i16 != 1) {
            if (i16 == 2) {
                com.tencent.mm.wallet_core.ui.r1.a0(walletBalanceManagerUI.getContext(), walletBalanceManagerUI.f167787s.f345115d, true);
                return;
            } else if (i16 == 3) {
                com.tencent.mm.wallet_core.ui.r1.d0(sVar.f345116e, sVar.f345117f, 0, 1061);
                return;
            } else {
                m2.s("MicroMsg.WalletBalanceManagerUI", "unknown type: %s", Integer.valueOf(i16));
                return;
            }
        }
        if (x8.K0(sVar.f345114c)) {
            return;
        }
        if (walletBalanceManagerUI.f167787s.f345114c.startsWith("weixin://wcpay/lqt/detail")) {
            b3.b(walletBalanceManagerUI.f167787s.f345114c);
            Intent intent = new Intent();
            intent.putExtra("key_account_type", 1);
            if (((mq4.p) bv4.n0.c(mq4.p.class)).startLqtDetailUseCaseInMMProcess(walletBalanceManagerUI.getContext())) {
                return;
            }
            oq4.l.j(walletBalanceManagerUI.getContext(), "wallet", ".balance.ui.lqt.WalletLqtDetailUI", intent, null);
            return;
        }
        if (walletBalanceManagerUI.f167787s.f345114c.startsWith("weixin://wcpay/lqt/save")) {
            b3.b(walletBalanceManagerUI.f167787s.f345114c);
            String strA = b3.a(walletBalanceManagerUI.f167787s.f345114c);
            new com.tencent.mm.plugin.wallet.balance.model.lqt.z().j().s(new o0(this, com.tencent.mm.wallet_core.ui.b2.e(walletBalanceManagerUI.getContext(), false, false, null), strA));
        }
    }
}
