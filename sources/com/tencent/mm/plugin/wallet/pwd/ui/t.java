package com.tencent.mm.plugin.wallet.pwd.ui;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes4.dex */
public class t extends com.tencent.mm.wallet_core.ui.x {

    /* renamed from: d */
    public final /* synthetic */ WalletDigitalCertUI f169056d;

    public t(WalletDigitalCertUI walletDigitalCertUI) {
        this.f169056d = walletDigitalCertUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.x, android.view.View.OnClickListener
    public void onClick(View view) {
        WalletDigitalCertUI walletDigitalCertUI = this.f169056d;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) walletDigitalCertUI.getContext(), 1, true);
        TextView textView = new TextView(walletDigitalCertUI.getContext());
        textView.setGravity(17);
        textView.setHeight(is4.a.b(walletDigitalCertUI.getContext(), 56));
        textView.setTextSize(12.0f);
        textView.setTextColor(walletDigitalCertUI.getResources().getColor(R.color.FG_1));
        textView.setText(walletDigitalCertUI.getString(R.string.kto, walletDigitalCertUI.getString(R.string.ktp)));
        i1Var.r(textView, false);
        i1Var.Q1 = true;
        i1Var.f198461i = new r(this);
        i1Var.f198469q = new s(this);
        i1Var.u();
    }
}
