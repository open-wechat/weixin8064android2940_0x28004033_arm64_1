package com.tencent.mm.plugin.remittance.ui;

import android.app.Dialog;
import android.content.Intent;
import com.tencent.mm.plugin.wallet.balance.ui.lqt.WalletLqtDetailUI;

/* loaded from: classes10.dex */
public class m4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public boolean f148511d = false;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Dialog f148512e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ RemittanceDetailUI f148513f;

    public m4(RemittanceDetailUI remittanceDetailUI, Dialog dialog) {
        this.f148513f = remittanceDetailUI;
        this.f148512e = dialog;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailUI", "WalletGetUserInfoEvent callback() hasCallback:%s", Boolean.valueOf(this.f148511d));
        if (!this.f148511d) {
            int i16 = RemittanceDetailUI.f148028j2;
            RemittanceDetailUI remittanceDetailUI = this.f148513f;
            remittanceDetailUI.getClass();
            Dialog dialog = this.f148512e;
            if (dialog != null) {
                dialog.dismiss();
            }
            Intent intent = new Intent(remittanceDetailUI, (Class<?>) WalletLqtDetailUI.class);
            intent.putExtra("key_account_type", 0);
            remittanceDetailUI.k7(intent, true);
        }
        this.f148511d = true;
    }
}
