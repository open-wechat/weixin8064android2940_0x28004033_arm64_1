package com.tencent.mm.plugin.account.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class a3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ LoginByMobileSendSmsUI f69404d;

    public a3(LoginByMobileSendSmsUI loginByMobileSendSmsUI) {
        this.f69404d = loginByMobileSendSmsUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/LoginByMobileSendSmsUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        LoginByMobileSendSmsUI loginByMobileSendSmsUI = this.f69404d;
        loginByMobileSendSmsUI.f69065y.setEnabled(false);
        loginByMobileSendSmsUI.C = true;
        com.tencent.mm.sdk.platformtools.e4 e4Var = loginByMobileSendSmsUI.B;
        if (e4Var != null) {
            e4Var.d();
            loginByMobileSendSmsUI.D = 15;
            loginByMobileSendSmsUI.f69063w = 0;
            loginByMobileSendSmsUI.B.c(0L, 1000L);
        } else {
            com.tencent.mm.sdk.platformtools.e4 e4Var2 = new com.tencent.mm.sdk.platformtools.e4(new x2(loginByMobileSendSmsUI), true);
            loginByMobileSendSmsUI.B = e4Var2;
            e4Var2.c(0L, 1000L);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/LoginByMobileSendSmsUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
