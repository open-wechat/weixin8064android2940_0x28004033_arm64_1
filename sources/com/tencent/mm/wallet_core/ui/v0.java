package com.tencent.mm.wallet_core.ui;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.tencent.mm.wallet_core.ui.formview.EditHintPasswdView;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public class v0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f200883d;

    /* renamed from: e */
    public final /* synthetic */ x0 f200884e;

    public v0(x0 x0Var, View view) {
        this.f200884e = x0Var;
        this.f200883d = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        x0 x0Var = this.f200884e;
        boolean zIsShown = x0Var.f200911i.mKBLayout.isShown();
        View view = this.f200883d;
        if (!zIsShown && view.isShown()) {
            x0Var.f200911i.showTenpayKB();
        }
        View view2 = x0Var.f200907e;
        if (view2 instanceof WalletFormView) {
            WalletFormView walletFormView = (WalletFormView) view2;
            if ((nt0.w1.J() || walletFormView.getEncrptType() == 100) && (!nt0.w1.J() || walletFormView.getEncrptType() == 0)) {
                x0Var.f200911i.mKeyboard.resetSecureAccessibility();
                x0Var.f200908f.setAccessibilityDelegate(null);
            } else {
                com.tencent.mm.wallet_core.e eVar = new com.tencent.mm.wallet_core.e(true);
                x0Var.f200911i.mKeyboard.setSecureAccessibility(eVar);
                x0Var.f200908f.setAccessibilityDelegate(eVar);
            }
        }
        if (x0Var.f200907e instanceof EditHintPasswdView) {
            com.tencent.mm.wallet_core.e eVar2 = new com.tencent.mm.wallet_core.e(true);
            x0Var.f200911i.getContext();
            Pattern pattern = r1.f200865a;
            x0Var.f200911i.mKeyboard.setSecureAccessibility(eVar2);
            x0Var.f200908f.setAccessibilityDelegate(eVar2);
        }
        View view3 = x0Var.f200907e;
        Pattern pattern2 = r1.f200865a;
        if (view3 instanceof EditHintPasswdView) {
            r1.Q(view3, x0Var.f200911i.mKeyboard);
        }
        x0Var.f200911i.setKBMode(x0Var.f200909g);
        x0Var.f200911i.mKeyboard.setInputEditText((EditText) view);
        ((InputMethodManager) x0Var.f200911i.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }
}
