package com.tencent.mm.plugin.wallet.balance.ui;

import android.app.Dialog;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public class w1 implements e65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Dialog f168507a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WalletBalanceSaveUI f168508b;

    public w1(WalletBalanceSaveUI walletBalanceSaveUI, Dialog dialog) {
        this.f168508b = walletBalanceSaveUI;
        this.f168507a = dialog;
    }

    @Override // e65.e
    public void a(Object obj) {
        Dialog dialog = this.f168507a;
        if (dialog != null) {
            dialog.dismiss();
        }
        m2.j("MicroMsg.WalletBalanceSaveUI", "fetch detail failed: %s", obj);
        if (obj != null) {
            boolean z16 = obj instanceof String;
            WalletBalanceSaveUI walletBalanceSaveUI = this.f168508b;
            co.a.makeText(walletBalanceSaveUI.getContext(), z16 ? obj.toString() : walletBalanceSaveUI.getString(R.string.kpu), 1).show();
        }
    }
}
