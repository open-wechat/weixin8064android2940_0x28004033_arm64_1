package com.tencent.mm.plugin.wallet.pwd.ui;

/* loaded from: classes10.dex */
public class f1 implements com.tencent.mm.wallet_core.ui.m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletLockCheckPwdUI f168982a;

    public f1(WalletLockCheckPwdUI walletLockCheckPwdUI) {
        this.f168982a = walletLockCheckPwdUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.m
    public void onVisibleStateChange(boolean z16) {
        this.f168982a.f168890e.post(new e1(this, z16));
    }
}
