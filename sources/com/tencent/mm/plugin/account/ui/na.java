package com.tencent.mm.plugin.account.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class na implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ v9 f69717d;

    public na(v9 v9Var) {
        this.f69717d = v9Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/MobileInputSmsPwdLoginLogic$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        v9 v9Var = this.f69717d;
        MobileInputUI mobileInputUI = v9Var.f69890d;
        mobileInputUI.K[1] = 1;
        mobileInputUI.I = 6;
        rg0.j1.d().a(145, v9Var);
        v9Var.g();
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/MobileInputSmsPwdLoginLogic$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
