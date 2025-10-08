package com.tencent.mm.plugin.wallet.pay.ui;

import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.plugin.wallet_core.model.FavorPayInfo;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.model.a2;

/* loaded from: classes10.dex */
public class h0 implements vf4.g0 {

    /* renamed from: a */
    public final /* synthetic */ WalletPayUI f168752a;

    public h0(WalletPayUI walletPayUI) {
        this.f168752a = walletPayUI;
    }

    @Override // vf4.g0
    public void a() {
        WalletPayUI walletPayUI = this.f168752a;
        m2.j(walletPayUI.f168695e, "click add new bankcard", null);
        rf4.n nVarA = rf4.n.a();
        if (nVarA.b()) {
            tw4.e1.r(walletPayUI.getContext(), nVarA.f345073b, walletPayUI.getString(R.string.yv));
            return;
        }
        PayInfo payInfo = walletPayUI.f168717v;
        a2.a(payInfo == null ? 0 : payInfo.f181649e, payInfo == null ? "" : payInfo.f181654m, 14, "");
        walletPayUI.L.dismiss();
        walletPayUI.L = null;
        walletPayUI.Q6();
    }

    @Override // vf4.g0
    public void b(String str, PayInfo payInfo, FavorPayInfo favorPayInfo, Bankcard bankcard) {
        WalletPayUI walletPayUI = this.f168752a;
        if (walletPayUI.f168718v1) {
            m2.s(walletPayUI.f168695e, "has received canceled", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(965L, 3L, 1L);
            return;
        }
        walletPayUI.setAuthState(true);
        walletPayUI.hideVKB();
        walletPayUI.f168703o = favorPayInfo;
        walletPayUI.f168702n = bankcard;
        String str2 = walletPayUI.f168695e;
        Object[] objArr = new Object[1];
        objArr[0] = favorPayInfo == null ? "" : favorPayInfo.toString();
        m2.j(str2, "WalletPwdDialog showAlert with favinfo %s", objArr);
        if (!x8.K0(str)) {
            PayInfo payInfo2 = walletPayUI.f168717v;
            a2.a(payInfo2 == null ? 0 : payInfo2.f181649e, payInfo2 == null ? "" : payInfo2.f181654m, 9, "");
        }
        walletPayUI.f168699i = str;
        walletPayUI.T6(false);
        com.tencent.mm.plugin.wallet_core.utils.a1.e();
    }

    @Override // vf4.g0
    public void onCancel() {
        WalletPayUI walletPayUI = this.f168752a;
        m2.j(walletPayUI.f168695e, "cashier dialog canceled", null);
        walletPayUI.f168718v1 = true;
        PayInfo payInfo = walletPayUI.f168717v;
        a2.a(payInfo == null ? 0 : payInfo.f181649e, payInfo == null ? "" : payInfo.f181654m, 10, "");
        if (walletPayUI.isTransparent()) {
            walletPayUI.finish();
        }
    }
}
