package com.tencent.mm.plugin.account.ui;

import android.widget.CompoundButton;

/* loaded from: classes9.dex */
public class qd implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RegAffiliateAccountUI f69781a;

    public qd(RegAffiliateAccountUI regAffiliateAccountUI) {
        this.f69781a = regAffiliateAccountUI;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z16) {
        RegAffiliateAccountUI.K6(this.f69781a);
    }
}
