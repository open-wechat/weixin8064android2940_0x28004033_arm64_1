package com.tencent.mm.plugin.wallet_core.ui;

/* loaded from: classes10.dex */
public class x3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletCheckPwdUI f170754d;

    public x3(WalletCheckPwdUI walletCheckPwdUI) {
        this.f170754d = walletCheckPwdUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f170754d.hideTenpayKB();
    }
}
