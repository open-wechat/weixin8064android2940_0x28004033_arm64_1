package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.app.Dialog;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class v1 implements e65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletLqtDetailUI f168388a;

    public v1(WalletLqtDetailUI walletLqtDetailUI) {
        this.f168388a = walletLqtDetailUI;
    }

    @Override // e65.e
    public void a(Object obj) {
        WalletLqtDetailUI walletLqtDetailUI = this.f168388a;
        Dialog dialog = walletLqtDetailUI.Z;
        if (dialog != null) {
            dialog.dismiss();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "close account failed: %s", obj);
        if (obj != null) {
            tw4.e1.x(walletLqtDetailUI.getContext(), obj instanceof String ? obj.toString() : walletLqtDetailUI.getString(R.string.kpu), "", walletLqtDetailUI.getString(R.string.f46425vi), new u1(this));
        }
    }
}
