package com.tencent.mm.plugin.wallet_core.ui;

/* loaded from: classes10.dex */
public class w3 implements com.tencent.mm.wallet_core.ui.m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletCheckPwdUI f170727a;

    public w3(WalletCheckPwdUI walletCheckPwdUI) {
        this.f170727a = walletCheckPwdUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.m
    public void onVisibleStateChange(boolean z16) {
        this.f170727a.f169953n.post(new v3(this, z16));
    }
}
