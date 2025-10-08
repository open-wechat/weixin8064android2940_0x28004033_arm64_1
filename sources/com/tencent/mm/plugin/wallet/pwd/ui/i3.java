package com.tencent.mm.plugin.wallet.pwd.ui;

import android.app.Dialog;
import android.text.SpannableString;
import com.tencent.mm.plugin.wallet_core.ui.d7;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.pe6;
import wq4.pw3;
import wq4.r55;

/* loaded from: classes8.dex */
public class i3 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ WalletUniversalPayOrderUI f169001a;

    public i3(WalletUniversalPayOrderUI walletUniversalPayOrderUI) {
        this.f169001a = walletUniversalPayOrderUI;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletUniversalPayOrderUI", "errType: %s, errCode: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        WalletUniversalPayOrderUI walletUniversalPayOrderUI = this.f169001a;
        Dialog dialog = walletUniversalPayOrderUI.f168952r;
        if (dialog != null) {
            dialog.dismiss();
        }
        if (fVar.f66520a != 0 || fVar.f66521b != 0) {
            com.tencent.mm.wallet_core.ui.r1.M(walletUniversalPayOrderUI.getContext(), "");
            return null;
        }
        r55 r55Var = (r55) fVar.f66523d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletUniversalPayOrderUI", "retcode: %s, retmsg: %s", Integer.valueOf(r55Var.f408777d), ((r55) fVar.f66523d).f408778e);
        if (r55Var.f408777d != 0) {
            com.tencent.mm.wallet_core.ui.r1.N(r55Var.f408778e);
            return null;
        }
        pe6 pe6Var = r55Var.f408779f;
        if (!x8.K0(pe6Var.f407316d)) {
            walletUniversalPayOrderUI.f168946i.setText(pe6Var.f407316d);
        }
        if (!x8.K0(pe6Var.f407317e)) {
            walletUniversalPayOrderUI.f168947m.setText(pe6Var.f407317e);
        }
        if (!x8.K0(pe6Var.f407318f)) {
            walletUniversalPayOrderUI.f168948n.setText(pe6Var.f407318f);
        }
        if (!x8.K0(pe6Var.f407319g)) {
            walletUniversalPayOrderUI.f168950p.setText(pe6Var.f407319g);
        }
        walletUniversalPayOrderUI.f168949o.setCheck(pe6Var.f407322m == 1);
        walletUniversalPayOrderUI.f168949o.setSwitchListener(new d3(walletUniversalPayOrderUI, pe6Var));
        pw3 pw3Var = pe6Var.f407320h;
        if (pw3Var == null || x8.K0(pw3Var.f407718d)) {
            walletUniversalPayOrderUI.f168951q.setVisibility(8);
        } else {
            d7 d7Var = new d7(2, new e3(walletUniversalPayOrderUI, pe6Var));
            SpannableString spannableString = new SpannableString(pe6Var.f407320h.f407718d);
            spannableString.setSpan(d7Var, 0, spannableString.length(), 18);
            walletUniversalPayOrderUI.f168951q.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0(walletUniversalPayOrderUI.getContext()));
            walletUniversalPayOrderUI.f168951q.setClickable(true);
            walletUniversalPayOrderUI.f168951q.setText(spannableString);
            walletUniversalPayOrderUI.f168951q.setVisibility(0);
        }
        o3 o3Var = walletUniversalPayOrderUI.f168943f;
        o3Var.f169031e = pe6Var.f407321i;
        o3Var.notifyDataSetChanged();
        return null;
    }
}
