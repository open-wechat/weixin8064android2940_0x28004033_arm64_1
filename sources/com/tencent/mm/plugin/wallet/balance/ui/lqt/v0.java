package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.app.Dialog;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class v0 implements e65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f168386a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WalletLqtDetailUI f168387b;

    public v0(WalletLqtDetailUI walletLqtDetailUI, int i16) {
        this.f168387b = walletLqtDetailUI;
        this.f168386a = i16;
    }

    @Override // e65.e
    public void a(Object obj) {
        WalletLqtDetailUI walletLqtDetailUI = this.f168387b;
        Dialog dialog = walletLqtDetailUI.Z;
        if (dialog != null) {
            dialog.dismiss();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "fetch detail failed: %s", obj);
        int i16 = this.f168386a - 1;
        if (i16 > 0) {
            walletLqtDetailUI.Q6(i16, false);
        } else if (obj != null) {
            tw4.e1.x(walletLqtDetailUI.getContext(), obj instanceof String ? obj.toString() : walletLqtDetailUI.getString(R.string.kpu), "", walletLqtDetailUI.getString(R.string.f46425vi), new i0(this));
        }
    }
}
