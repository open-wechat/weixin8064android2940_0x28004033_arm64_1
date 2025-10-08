package com.tencent.mm.plugin.wallet.pwd.ui;

import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.view.ViewStub;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.ui.b4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;

/* loaded from: classes10.dex */
public class h0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WalletForgotPwdUI f168991d;

    public h0(WalletForgotPwdUI walletForgotPwdUI) {
        this.f168991d = walletForgotPwdUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        SpannableString spannableString;
        WalletForgotPwdUI walletForgotPwdUI = this.f168991d;
        walletForgotPwdUI.f168856h.notifyDataSetChanged();
        walletForgotPwdUI.getClass();
        if (!"1".equals(((pb0.a3) bv4.n0.c(pb0.a3.class)).Ka().x0().field_reset_passwd_flag)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletForgotPwdUI", "hy: not support bind new", null);
            return;
        }
        if (x8.K0(((pb0.a3) bv4.n0.c(pb0.a3.class)).Ka().x0().field_find_passwd_url)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletForgotPwdUI", "hy: support bind new directly", null);
            ((ViewStub) walletForgotPwdUI.findViewById(R.id.gct)).inflate();
            ((WalletFormView) walletForgotPwdUI.findViewById(R.id.aih)).setOnClickListener(new j0(walletForgotPwdUI));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletForgotPwdUI", "hy: support bind new h5", null);
        ((ViewStub) walletForgotPwdUI.findViewById(R.id.gcu)).inflate();
        TextView textView = (TextView) walletForgotPwdUI.findViewById(R.id.gcv);
        b4 b4Var = new b4(walletForgotPwdUI);
        b4Var.f170114d = new i0(walletForgotPwdUI);
        if (((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().t()) {
            String string = walletForgotPwdUI.getString(R.string.ktf);
            spannableString = new SpannableString(string);
            spannableString.setSpan(b4Var, string.length() - 12, string.length(), 33);
        } else {
            String string2 = walletForgotPwdUI.getString(R.string.ktg);
            spannableString = new SpannableString(string2);
            spannableString.setSpan(b4Var, 0, string2.length(), 18);
        }
        textView.setText(spannableString);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }
}
