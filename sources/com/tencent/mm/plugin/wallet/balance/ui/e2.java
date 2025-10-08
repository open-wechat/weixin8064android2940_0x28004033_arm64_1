package com.tencent.mm.plugin.wallet.balance.ui;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import tw4.u7;

/* loaded from: classes10.dex */
public class e2 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBalanceSaveUI f167857d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(WalletBalanceSaveUI walletBalanceSaveUI) {
        super(false);
        this.f167857d = walletBalanceSaveUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        WalletBalanceSaveUI walletBalanceSaveUI = this.f167857d;
        walletBalanceSaveUI.f167803e = x8.F(walletBalanceSaveUI.f167807i.getText(), 0.0d);
        if (walletBalanceSaveUI.f167803e <= 0.0d || !walletBalanceSaveUI.f167807i.n()) {
            u7.makeText(walletBalanceSaveUI.getContext(), R.string.kfm, 0).show();
        } else {
            walletBalanceSaveUI.hideWcKb();
            walletBalanceSaveUI.L6();
        }
    }
}
