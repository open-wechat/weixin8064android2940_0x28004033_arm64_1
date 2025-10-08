package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.app.Dialog;
import com.tencent.mm.R;

/* loaded from: classes4.dex */
public class w1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ x1 f168399d;

    public w1(x1 x1Var) {
        this.f168399d = x1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        x1 x1Var = this.f168399d;
        Dialog dialog = x1Var.f168414a.Z;
        if (dialog != null) {
            dialog.dismiss();
        }
        WalletLqtDetailUI walletLqtDetailUI = x1Var.f168414a;
        co.a.makeText(walletLqtDetailUI, walletLqtDetailUI.getString(R.string.koy), 1).show();
    }
}
