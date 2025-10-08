package com.tencent.mm.plugin.wallet_core.ui;

import android.content.DialogInterface;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class s7 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ DialogInterface.OnCancelListener f170582d;

    /* renamed from: e */
    public final /* synthetic */ v7 f170583e;

    public s7(v7 v7Var, DialogInterface.OnCancelListener onCancelListener) {
        this.f170583e = v7Var;
        this.f170582d = onCancelListener;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletPwdCustomDialog$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        DialogInterface.OnCancelListener onCancelListener = this.f170582d;
        if (onCancelListener != null) {
            onCancelListener.onCancel(null);
        }
        v7 v7Var = this.f170583e;
        t7 t7Var = v7Var.f170655w;
        if (t7Var != null) {
            ((com.tencent.mm.plugin.wallet.pay.ui.w) t7Var).f168799a.finish();
        }
        v7Var.cancel();
        if (v7Var.A.isShown()) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11977, 1, 0, 1, 0, 0, 0);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11977, 0, 0, 1, 0, 0, 0);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletPwdCustomDialog$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
