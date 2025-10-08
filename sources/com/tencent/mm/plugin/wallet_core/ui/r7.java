package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class r7 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ v7 f170568d;

    public r7(v7 v7Var) {
        this.f170568d = v7Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletPwdCustomDialog$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f170568d.e();
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletPwdCustomDialog$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
