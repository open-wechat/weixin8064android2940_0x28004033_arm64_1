package com.tencent.mm.plugin.wallet.pwd.ui;

import com.tencent.mm.R;
import tw4.u7;

/* loaded from: classes7.dex */
public class p implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f169032a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WalletDelayTransferSettingUI f169033b;

    public p(WalletDelayTransferSettingUI walletDelayTransferSettingUI, com.tencent.mm.ui.widget.dialog.o3 o3Var) {
        this.f169033b = walletDelayTransferSettingUI;
        this.f169032a = o3Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public void a() {
        this.f169032a.z();
        int i16 = WalletDelayTransferSettingUI.f168824v;
        WalletDelayTransferSettingUI walletDelayTransferSettingUI = this.f169033b;
        if (walletDelayTransferSettingUI.M6(16)) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23319, Integer.valueOf(walletDelayTransferSettingUI.f168837t), Integer.valueOf(walletDelayTransferSettingUI.f168838u), 2);
        } else if (walletDelayTransferSettingUI.M6(32)) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23319, Integer.valueOf(walletDelayTransferSettingUI.f168837t), Integer.valueOf(walletDelayTransferSettingUI.f168838u), 3);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23319, Integer.valueOf(walletDelayTransferSettingUI.f168837t), Integer.valueOf(walletDelayTransferSettingUI.f168838u), 1);
        }
        rg0.j1.i();
        rg0.j1.u().d().w(147457, Long.valueOf(walletDelayTransferSettingUI.f168826f));
        u7.i(walletDelayTransferSettingUI.getContext(), walletDelayTransferSettingUI.getString(R.string.f49270kl2), R.raw.icons_filled_done);
        walletDelayTransferSettingUI.finish();
    }
}
