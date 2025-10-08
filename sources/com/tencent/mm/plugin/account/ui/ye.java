package com.tencent.mm.plugin.account.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class ye implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RegByMobileSendSmsUI f69979d;

    public ye(RegByMobileSendSmsUI regByMobileSendSmsUI) {
        this.f69979d = regByMobileSendSmsUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/RegByMobileSendSmsUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RegByMobileSendSmsUI regByMobileSendSmsUI = this.f69979d;
        regByMobileSendSmsUI.f69286r.setEnabled(false);
        regByMobileSendSmsUI.f69288t = true;
        com.tencent.mm.sdk.platformtools.e4 e4Var = regByMobileSendSmsUI.f69287s;
        if (e4Var != null) {
            e4Var.d();
            regByMobileSendSmsUI.f69289u = 15;
            regByMobileSendSmsUI.f69284p = 0;
            regByMobileSendSmsUI.f69287s.c(0L, 1000L);
        } else {
            com.tencent.mm.sdk.platformtools.e4 e4Var2 = new com.tencent.mm.sdk.platformtools.e4(new we(regByMobileSendSmsUI), true);
            regByMobileSendSmsUI.f69287s = e4Var2;
            e4Var2.c(0L, 1000L);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/RegByMobileSendSmsUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
