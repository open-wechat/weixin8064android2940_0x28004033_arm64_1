package com.tencent.mm.plugin.wallet.pwd.ui;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes4.dex */
public class z extends com.tencent.mm.wallet_core.ui.x {

    /* renamed from: d */
    public final /* synthetic */ WalletDigitalCertUI f169110d;

    public z(WalletDigitalCertUI walletDigitalCertUI) {
        this.f169110d = walletDigitalCertUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.x, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getTag() instanceof com.tencent.mm.wallet_core.model.o1) {
            com.tencent.mm.wallet_core.model.o1 o1Var = (com.tencent.mm.wallet_core.model.o1) view.getTag();
            WalletDigitalCertUI walletDigitalCertUI = this.f169110d;
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) walletDigitalCertUI.getContext(), 1, true);
            TextView textView = new TextView(walletDigitalCertUI.getContext());
            textView.setGravity(17);
            textView.setHeight(is4.a.b(walletDigitalCertUI.getContext(), 56));
            textView.setTextSize(12.0f);
            textView.setTextColor(walletDigitalCertUI.getResources().getColor(R.color.FG_1));
            textView.setText(walletDigitalCertUI.getString(R.string.kto, o1Var.f200601a));
            i1Var.r(textView, false);
            i1Var.Q1 = true;
            i1Var.f198461i = new x(this);
            i1Var.f198469q = new y(this, o1Var);
            i1Var.u();
        }
    }
}
