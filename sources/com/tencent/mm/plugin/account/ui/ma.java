package com.tencent.mm.plugin.account.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class ma implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ v9 f69700d;

    public ma(v9 v9Var) {
        this.f69700d = v9Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/MobileInputSmsPwdLoginLogic$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        v9 v9Var = this.f69700d;
        MobileInputUI mobileInputUI = v9Var.f69890d;
        mobileInputUI.K[1] = 2;
        mobileInputUI.I = 7;
        mobileInputUI.f69183i.b();
        rg0.j1.d().s(145, v9Var);
        v9Var.g();
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/MobileInputSmsPwdLoginLogic$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
