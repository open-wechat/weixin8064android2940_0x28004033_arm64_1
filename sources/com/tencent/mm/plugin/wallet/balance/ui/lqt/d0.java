package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.app.Dialog;
import com.tencent.mm.R;
import wq4.t86;
import wq4.ve4;

/* loaded from: classes8.dex */
public class d0 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ Dialog f168111a;

    /* renamed from: b */
    public final /* synthetic */ WalletLqtBalanceAutoTransferUI f168112b;

    public d0(WalletLqtBalanceAutoTransferUI walletLqtBalanceAutoTransferUI, Dialog dialog) {
        this.f168112b = walletLqtBalanceAutoTransferUI;
        this.f168111a = dialog;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtBalanceAutoTransferUI", "modify back: %s, %s, %s", Integer.valueOf(fVar.f66521b), Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66520a));
        Dialog dialog = this.f168111a;
        if (dialog != null) {
            dialog.dismiss();
        }
        int i16 = fVar.f66520a;
        WalletLqtBalanceAutoTransferUI walletLqtBalanceAutoTransferUI = this.f168112b;
        if (i16 != 0 || fVar.f66521b != 0) {
            com.tencent.mm.wallet_core.ui.r1.M(walletLqtBalanceAutoTransferUI.getContext(), fVar.f66522c);
            return null;
        }
        if (((ve4) fVar.f66523d).f412453d != 0) {
            com.tencent.mm.wallet_core.ui.r1.O(walletLqtBalanceAutoTransferUI.getContext(), ((ve4) fVar.f66523d).f412454e);
            return null;
        }
        t86 t86Var = walletLqtBalanceAutoTransferUI.f167913q;
        walletLqtBalanceAutoTransferUI.getClass();
        if (t86Var != null) {
            walletLqtBalanceAutoTransferUI.f167907h.setText(walletLqtBalanceAutoTransferUI.M6(t86Var, R.string.kop));
            return null;
        }
        walletLqtBalanceAutoTransferUI.f167907h.setText("");
        return null;
    }
}
