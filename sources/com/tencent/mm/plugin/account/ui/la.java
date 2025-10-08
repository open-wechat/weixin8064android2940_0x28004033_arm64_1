package com.tencent.mm.plugin.account.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class la implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ v9 f69679d;

    public la(v9 v9Var) {
        this.f69679d = v9Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/MobileInputSmsPwdLoginLogic$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        v9 v9Var = this.f69679d;
        v9Var.d(v9Var.f69893g);
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/MobileInputSmsPwdLoginLogic$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
