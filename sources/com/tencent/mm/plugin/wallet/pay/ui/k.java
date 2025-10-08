package com.tencent.mm.plugin.wallet.pay.ui;

import android.view.View;
import com.tencent.mm.plugin.wallet_core.model.FavorPayInfo;
import com.tencent.mm.plugin.wallet_core.ui.n8;
import com.tencent.mm.wallet_core.ui.z1;

/* loaded from: classes10.dex */
public class k extends z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletChangeBankcardUI f168760d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(WalletChangeBankcardUI walletChangeBankcardUI) {
        super(false);
        this.f168760d = walletChangeBankcardUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        WalletChangeBankcardUI walletChangeBankcardUI = this.f168760d;
        n8 n8Var = walletChangeBankcardUI.f168636h;
        if (n8Var != null) {
            n8Var.dismiss();
        }
        walletChangeBankcardUI.M6(false);
        walletChangeBankcardUI.f168641p.c(walletChangeBankcardUI.f168637i, true);
        walletChangeBankcardUI.f168647v = (FavorPayInfo) view.getTag();
        FavorPayInfo favorPayInfo = walletChangeBankcardUI.f168647v;
        if (favorPayInfo != null) {
            favorPayInfo.f169639h = "";
        }
        walletChangeBankcardUI.getInput().putParcelable("key_favor_pay_info", walletChangeBankcardUI.f168647v);
        walletChangeBankcardUI.S6();
        walletChangeBankcardUI.setContentViewVisibility(0);
        walletChangeBankcardUI.f168649x = null;
    }
}
