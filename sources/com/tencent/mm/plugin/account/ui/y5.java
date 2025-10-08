package com.tencent.mm.plugin.account.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class y5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ LoginSmsUI f69969d;

    public y5(LoginSmsUI loginSmsUI) {
        this.f69969d = loginSmsUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/LoginSmsUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        LoginSmsUI loginSmsUI = this.f69969d;
        String str = loginSmsUI.f69085y;
        int i16 = LoginSmsUI.f69110x0;
        loginSmsUI.X6(str);
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/LoginSmsUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
