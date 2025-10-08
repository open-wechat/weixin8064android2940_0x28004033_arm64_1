package com.tencent.mm.plugin.wallet.pay.ui;

import com.tencent.mm.plugin.wallet_core.model.FavorPayInfo;
import com.tencent.mm.plugin.wallet_core.ui.m8;
import com.tencent.mm.plugin.wallet_core.ui.n8;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class j implements m8 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletChangeBankcardUI f168757a;

    public j(WalletChangeBankcardUI walletChangeBankcardUI) {
        this.f168757a = walletChangeBankcardUI;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.m8
    public void a(String str, FavorPayInfo favorPayInfo, boolean z16) {
        WalletChangeBankcardUI walletChangeBankcardUI = this.f168757a;
        if (walletChangeBankcardUI.f168651z) {
            m2.s("MicroMsg.WalletChangeBankcardUI", "has receive cancel", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(965L, 3L, 1L);
            return;
        }
        walletChangeBankcardUI.f168647v = favorPayInfo;
        walletChangeBankcardUI.getInput().putParcelable("key_favor_pay_info", walletChangeBankcardUI.f168647v);
        FavorPayInfo favorPayInfo2 = walletChangeBankcardUI.f168647v;
        if (favorPayInfo2 == null || !z16) {
            walletChangeBankcardUI.f168646u = str;
            walletChangeBankcardUI.hideVKB();
            walletChangeBankcardUI.L6(str);
            walletChangeBankcardUI.f168649x = null;
            return;
        }
        if (favorPayInfo2 != null) {
            walletChangeBankcardUI.M6(true);
            walletChangeBankcardUI.f168641p.c(walletChangeBankcardUI.f168637i, false);
        }
        n8 n8Var = walletChangeBankcardUI.f168636h;
        if (n8Var != null) {
            n8Var.dismiss();
        }
        walletChangeBankcardUI.S6();
        walletChangeBankcardUI.setContentViewVisibility(0);
    }
}
