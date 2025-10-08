package com.tencent.mm.plugin.wallet.pay.ui;

import android.widget.Button;
import android.widget.CompoundButton;

/* loaded from: classes10.dex */
public class z0 implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.g0 f168807a;

    public z0(WalletPayUI walletPayUI, com.tencent.mm.ui.widget.dialog.g0 g0Var) {
        this.f168807a = g0Var;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z16) {
        Button buttonG = this.f168807a.g(-2);
        if (z16) {
            buttonG.setEnabled(false);
        } else {
            buttonG.setEnabled(true);
        }
    }
}
