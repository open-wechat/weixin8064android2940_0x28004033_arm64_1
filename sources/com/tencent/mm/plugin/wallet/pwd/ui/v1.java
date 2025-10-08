package com.tencent.mm.plugin.wallet.pwd.ui;

import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes10.dex */
public class v1 implements com.tencent.mm.ui.base.preference.r0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ rf4.m1 f169077a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WalletPasswordSettingUI f169078b;

    public v1(WalletPasswordSettingUI walletPasswordSettingUI, rf4.m1 m1Var) {
        this.f169078b = walletPasswordSettingUI;
        this.f169077a = m1Var;
    }

    @Override // com.tencent.mm.ui.base.preference.r0
    public boolean a(Preference preference) {
        int i16 = WalletPasswordSettingUI.H;
        WalletPasswordSettingUI walletPasswordSettingUI = this.f169078b;
        walletPasswordSettingUI.S6(this.f169077a);
        walletPasswordSettingUI.C = true;
        return true;
    }
}
