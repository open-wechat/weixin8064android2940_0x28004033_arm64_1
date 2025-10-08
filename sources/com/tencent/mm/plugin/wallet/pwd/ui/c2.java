package com.tencent.mm.plugin.wallet.pwd.ui;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.autogen.events.WalletGetUserInfoEvent;
import dl.k10;

/* loaded from: classes10.dex */
public class c2 implements com.tencent.mm.wallet_core.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletPasswordSettingUI f168966a;

    public c2(WalletPasswordSettingUI walletPasswordSettingUI) {
        this.f168966a = walletPasswordSettingUI;
    }

    @Override // com.tencent.mm.wallet_core.g
    public Intent onProcessEnd(int i16, Bundle bundle) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", "end readname process", null);
        int i17 = WalletPasswordSettingUI.H;
        this.f168966a.P6(false);
        WalletGetUserInfoEvent walletGetUserInfoEvent = new WalletGetUserInfoEvent();
        k10 k10Var = walletGetUserInfoEvent.f52299g;
        if (i16 == -1) {
            k10Var.f213374a = 17;
        } else if (i16 == 0) {
            k10Var.f213374a = 18;
        } else {
            k10Var.f213374a = 0;
        }
        walletGetUserInfoEvent.f52300h.f213458a = new b2(this);
        walletGetUserInfoEvent.e();
        return null;
    }
}
