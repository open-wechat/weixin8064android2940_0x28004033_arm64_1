package com.tencent.mm.plugin.wallet_core.ui;

import android.widget.CompoundButton;

/* loaded from: classes10.dex */
public class x2 implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletCardImportUI f170753a;

    public x2(WalletCardImportUI walletCardImportUI) {
        this.f170753a = walletCardImportUI;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z16) {
        int i16 = WalletCardImportUI.M;
        this.f170753a.L6();
    }
}
