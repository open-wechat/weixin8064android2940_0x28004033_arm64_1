package com.tencent.mm.plugin.wallet.pwd.ui;

import com.tencent.mm.ui.base.preference.CheckBoxPreference;

/* loaded from: classes10.dex */
public class x1 implements com.tencent.mm.wallet_core.model.q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f169096a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WalletPasswordSettingUI f169097b;

    public x1(WalletPasswordSettingUI walletPasswordSettingUI, int i16) {
        this.f169097b = walletPasswordSettingUI;
        this.f169096a = i16;
    }

    @Override // com.tencent.mm.wallet_core.model.q
    public void a(int i16, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", "showProtocalBottomDialog click next", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(24835, 2, 2);
        WalletPasswordSettingUI walletPasswordSettingUI = this.f169097b;
        walletPasswordSettingUI.f168916u.f422907g = false;
        walletPasswordSettingUI.D = true;
        walletPasswordSettingUI.N6(this.f169096a);
    }

    @Override // com.tencent.mm.wallet_core.model.q
    public void onCancel() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", "showProtocalBottomDialog click cancel", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(24835, 2, 3);
        WalletPasswordSettingUI walletPasswordSettingUI = this.f169097b;
        walletPasswordSettingUI.D = true;
        CheckBoxPreference checkBoxPreference = walletPasswordSettingUI.f168906h;
        checkBoxPreference.W(true ^ checkBoxPreference.V());
        ((com.tencent.mm.ui.base.preference.h0) walletPasswordSettingUI.f168903e).notifyDataSetChanged();
    }
}
