package com.tencent.mm.plugin.wallet.pay.ui;

import com.tencent.mm.plugin.wallet_core.model.FavorPayInfo;
import com.tencent.mm.plugin.wallet_core.ui.m8;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.model.a2;

/* loaded from: classes10.dex */
public class i0 implements m8 {

    /* renamed from: a */
    public final /* synthetic */ WalletPayUI f168755a;

    public i0(WalletPayUI walletPayUI) {
        this.f168755a = walletPayUI;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.m8
    public void a(String str, FavorPayInfo favorPayInfo, boolean z16) {
        WalletPayUI walletPayUI = this.f168755a;
        if (walletPayUI.f168718v1) {
            m2.s(walletPayUI.f168695e, "has received canceled", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(965L, 3L, 1L);
            return;
        }
        walletPayUI.setAuthState(true);
        walletPayUI.hideVKB();
        walletPayUI.f168703o = favorPayInfo;
        String str2 = walletPayUI.f168695e;
        Object[] objArr = new Object[2];
        objArr[0] = favorPayInfo == null ? "" : favorPayInfo.toString();
        objArr[1] = Boolean.valueOf(z16);
        m2.j(str2, "WalletPwdDialog showAlert with favinfo %s isNeedChangeBankcard %s", objArr);
        if (walletPayUI.f168703o != null && z16) {
            walletPayUI.Z6(-100, true);
            return;
        }
        if (!x8.K0(str)) {
            PayInfo payInfo = walletPayUI.f168717v;
            a2.a(payInfo == null ? 0 : payInfo.f181649e, payInfo == null ? "" : payInfo.f181654m, 9, "");
        }
        walletPayUI.f168699i = str;
        walletPayUI.T6(false);
        com.tencent.mm.plugin.wallet_core.utils.a1.e();
        walletPayUI.M = null;
    }
}
