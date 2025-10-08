package com.tencent.mm.plugin.wallet_core.ui;

/* loaded from: classes10.dex */
public class y8 implements com.tencent.mm.wallet_core.ui.m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletSetPasswordUI f170781a;

    public y8(WalletSetPasswordUI walletSetPasswordUI) {
        this.f170781a = walletSetPasswordUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.m
    public void onVisibleStateChange(boolean z16) {
        this.f170781a.f170067h.post(new x8(this, z16));
    }
}
