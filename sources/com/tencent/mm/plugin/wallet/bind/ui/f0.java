package com.tencent.mm.plugin.wallet.bind.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.kinda.gen.UseCaseCallback;
import com.tencent.mm.wallet_core.model.i1;

/* loaded from: classes10.dex */
public final class f0 implements UseCaseCallback {

    /* renamed from: a */
    public final /* synthetic */ g0 f168609a;

    public f0(g0 g0Var) {
        this.f168609a = g0Var;
    }

    @Override // com.tencent.kinda.gen.UseCaseCallback
    public void call(ITransmitKvData data) {
        WalletBindUI walletBindUI;
        kotlin.jvm.internal.o.g(data, "data");
        int i16 = data.getInt("retcode");
        g0 g0Var = this.f168609a;
        if (i16 == 3) {
            vc5.g.c("MicroMsg.WalletJSAPIBindCardUIC", "callback from kinda, native jsapi bind card");
            AppCompatActivity activity = g0Var.getActivity();
            walletBindUI = activity instanceof WalletBindUI ? (WalletBindUI) activity : null;
            if (walletBindUI != null) {
                i1.b(4);
                if (walletBindUI.getIntent() == null) {
                    walletBindUI.R6("");
                    return;
                }
                String stringExtra = walletBindUI.getIntent().getStringExtra("appId");
                String stringExtra2 = walletBindUI.getIntent().getStringExtra("timeStamp");
                String stringExtra3 = walletBindUI.getIntent().getStringExtra("nonceStr");
                String stringExtra4 = walletBindUI.getIntent().getStringExtra("packageExt");
                String stringExtra5 = walletBindUI.getIntent().getStringExtra("signtype");
                String stringExtra6 = walletBindUI.getIntent().getStringExtra("paySignature");
                String stringExtra7 = walletBindUI.getIntent().getStringExtra("url");
                int intExtra = walletBindUI.getIntent().getIntExtra("pay_channel", 0);
                if (walletBindUI.f168558h == 6) {
                    walletBindUI.f168562o = new jf4.d(stringExtra, stringExtra2, stringExtra3, stringExtra4, stringExtra5, stringExtra6, stringExtra7, 2, "getBrandWCPayCreateCreditCardRequest", intExtra);
                } else {
                    walletBindUI.f168562o = new jf4.d(stringExtra, stringExtra2, stringExtra3, stringExtra4, stringExtra5, stringExtra6, stringExtra7, 1, "getBrandWCPayBindCardRequest", intExtra);
                }
                walletBindUI.doSceneForceProgress(walletBindUI.f168562o);
                return;
            }
            return;
        }
        if (data.getInt("retcode") == 1) {
            vc5.g.c("MicroMsg.WalletJSAPIBindCardUIC", "callback from kinda, liteapp jsapi bind card succ");
            AppCompatActivity activity2 = g0Var.getActivity();
            WalletBindUI walletBindUI2 = activity2 instanceof WalletBindUI ? (WalletBindUI) activity2 : null;
            if (walletBindUI2 != null) {
                walletBindUI2.f168556f = true;
            }
            AppCompatActivity activity3 = g0Var.getActivity();
            walletBindUI = activity3 instanceof WalletBindUI ? (WalletBindUI) activity3 : null;
            if (walletBindUI != null) {
                walletBindUI.O6(true, true);
                return;
            }
            return;
        }
        if (data.getInt("retcode") != -1) {
            if (data.getInt("retcode") == 2) {
                vc5.g.c("MicroMsg.WalletJSAPIBindCardUIC", "callback from kinda, liteapp jsapi bind card realname");
                return;
            }
            return;
        }
        vc5.g.c("MicroMsg.WalletJSAPIBindCardUIC", "callback from kinda, liteapp jsapi bind card calcen");
        AppCompatActivity activity4 = g0Var.getActivity();
        WalletBindUI walletBindUI3 = activity4 instanceof WalletBindUI ? (WalletBindUI) activity4 : null;
        if (walletBindUI3 != null) {
            walletBindUI3.f168556f = true;
        }
        AppCompatActivity activity5 = g0Var.getActivity();
        walletBindUI = activity5 instanceof WalletBindUI ? (WalletBindUI) activity5 : null;
        if (walletBindUI != null) {
            walletBindUI.O6(false, true);
        }
    }
}
