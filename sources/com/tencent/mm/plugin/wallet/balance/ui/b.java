package com.tencent.mm.plugin.wallet.balance.ui;

import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.plugin.wallet_core.model.FavorPayInfo;
import com.tencent.mm.pluginsdk.wallet.PayInfo;

/* loaded from: classes10.dex */
public class b implements vf4.g0 {

    /* renamed from: a */
    public final /* synthetic */ WalletBalanceFetchPwdInputUI f167836a;

    public b(WalletBalanceFetchPwdInputUI walletBalanceFetchPwdInputUI) {
        this.f167836a = walletBalanceFetchPwdInputUI;
    }

    @Override // vf4.g0
    public void a() {
    }

    @Override // vf4.g0
    public void b(String str, PayInfo payInfo, FavorPayInfo favorPayInfo, Bankcard bankcard) {
        WalletBalanceFetchPwdInputUI walletBalanceFetchPwdInputUI = this.f167836a;
        if (walletBalanceFetchPwdInputUI.getProcess() != null) {
            walletBalanceFetchPwdInputUI.getNetController().d(str);
        }
    }

    @Override // vf4.g0
    public void onCancel() {
        WalletBalanceFetchPwdInputUI walletBalanceFetchPwdInputUI = this.f167836a;
        walletBalanceFetchPwdInputUI.finish();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16398, walletBalanceFetchPwdInputUI.f167740h, 8, "", "");
    }
}
