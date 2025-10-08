package com.tencent.mm.plugin.wallet_core.ui;

import android.widget.RadioGroup;

/* loaded from: classes10.dex */
public class c2 implements RadioGroup.OnCheckedChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletCardElementUI f170138a;

    public c2(WalletCardElementUI walletCardElementUI) {
        this.f170138a = walletCardElementUI;
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup radioGroup, int i16) {
        this.f170138a.f169873g2 = i16;
    }
}
