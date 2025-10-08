package com.tencent.mm.plugin.aa.ui;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.formview.EditHintPasswdView;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public class x1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f68655d;

    /* renamed from: e */
    public final /* synthetic */ z1 f68656e;

    public x1(z1 z1Var, View view) {
        this.f68656e = z1Var;
        this.f68655d = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        z1 z1Var = this.f68656e;
        boolean zIsShown = ((WalletBaseUI) z1Var.f68684i).mKBLayout.isShown();
        View view = this.f68655d;
        if (!zIsShown && view.isShown()) {
            if (z1Var.f68680e || !((WalletBaseUI) z1Var.f68684i).isVKBFirstTimeShown) {
                z1Var.f68684i.showTenpayKB();
            }
            ((WalletBaseUI) z1Var.f68684i).isVKBFirstTimeShown = false;
            BaseAAPresenterActivity.Q6(z1Var.f68684i, z1Var.f68681f);
        }
        View view2 = z1Var.f68682g;
        if (view2 instanceof WalletFormView) {
            WalletFormView walletFormView = (WalletFormView) view2;
            if ((nt0.w1.J() || walletFormView.getEncrptType() == 100) && (!nt0.w1.J() || walletFormView.getEncrptType() == 0)) {
                ((WalletBaseUI) z1Var.f68684i).mKeyboard.resetSecureAccessibility();
                z1Var.f68681f.setAccessibilityDelegate(null);
            } else {
                com.tencent.mm.wallet_core.e eVar = new com.tencent.mm.wallet_core.e(true);
                ((WalletBaseUI) z1Var.f68684i).mKeyboard.setSecureAccessibility(eVar);
                z1Var.f68681f.setAccessibilityDelegate(eVar);
            }
        }
        if (z1Var.f68682g instanceof EditHintPasswdView) {
            com.tencent.mm.wallet_core.e eVar2 = new com.tencent.mm.wallet_core.e(true);
            z1Var.f68684i.getContext();
            Pattern pattern = com.tencent.mm.wallet_core.ui.r1.f200865a;
            ((WalletBaseUI) z1Var.f68684i).mKeyboard.setSecureAccessibility(eVar2);
            z1Var.f68681f.setAccessibilityDelegate(eVar2);
        }
        View view3 = z1Var.f68682g;
        Pattern pattern2 = com.tencent.mm.wallet_core.ui.r1.f200865a;
        if (view3 instanceof EditHintPasswdView) {
            com.tencent.mm.wallet_core.ui.r1.Q(view3, ((WalletBaseUI) z1Var.f68684i).mKeyboard);
        }
        z1Var.f68684i.setKBMode(z1Var.f68683h);
        ((WalletBaseUI) z1Var.f68684i).mKeyboard.setInputEditText((EditText) view);
        ((InputMethodManager) z1Var.f68684i.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }
}
