package com.tencent.mm.plugin.wallet_core.ui;

import android.os.Bundle;

/* loaded from: classes10.dex */
public class w8 implements z95.t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletSetPasswordUI f170738a;

    public w8(WalletSetPasswordUI walletSetPasswordUI) {
        this.f170738a = walletSetPasswordUI;
    }

    @Override // z95.t
    public void onInputValidChange(boolean z16) {
        if (z16) {
            WalletSetPasswordUI walletSetPasswordUI = this.f170738a;
            String md5Value = walletSetPasswordUI.f170064e.getMd5Value();
            Bundle bundle = new Bundle();
            bundle.putString("key_new_pwd1", md5Value);
            walletSetPasswordUI.f170064e.a();
            com.tencent.mm.wallet_core.a.d(walletSetPasswordUI, bundle);
        }
    }
}
