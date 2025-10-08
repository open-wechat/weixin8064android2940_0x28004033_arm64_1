package com.tencent.mm.plugin.wallet.pwd.ui;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;

/* loaded from: classes10.dex */
public class l0 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bankcard f169011d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m0 f169012e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(m0 m0Var, Bankcard bankcard) {
        super(false);
        this.f169012e = m0Var;
        this.f169011d = bankcard;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        m0 m0Var = this.f169012e;
        Bankcard bankcard = this.f169011d;
        if (bankcard == null || bankcard.field_bankcardState != 1) {
            WalletForgotPwdUI walletForgotPwdUI = m0Var.f169020f;
            walletForgotPwdUI.f168855g = bankcard;
            walletForgotPwdUI.f168862q = false;
            walletForgotPwdUI.M6();
            return;
        }
        com.tencent.mm.ui.widget.dialog.f0 f0Var = new com.tencent.mm.ui.widget.dialog.f0(m0Var.f169018d);
        f0Var.d(R.string.f49276km2);
        f0Var.f(R.string.f49277km3);
        f0Var.f198396b.E = new k0(this);
        f0Var.e(R.string.f46426vj);
        f0Var.f198396b.A = false;
        f0Var.a().show();
    }
}
