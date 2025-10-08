package com.tencent.mm.plugin.wallet_core.ui;

import android.content.DialogInterface;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class j8 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DialogInterface.OnCancelListener f170329d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n8 f170330e;

    public j8(n8 n8Var, DialogInterface.OnCancelListener onCancelListener) {
        this.f170330e = n8Var;
        this.f170329d = onCancelListener;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletPwdDialog$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        DialogInterface.OnCancelListener onCancelListener = this.f170329d;
        if (onCancelListener != null) {
            onCancelListener.onCancel(null);
        }
        n8 n8Var = this.f170330e;
        k8 k8Var = n8Var.E;
        if (k8Var != null) {
            ((com.tencent.mm.plugin.offline.ui.w0) k8Var).a();
        }
        n8Var.cancel();
        if (n8Var.M.isShown()) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11977, 1, 0, 1, 0, 0, 0);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11977, 0, 0, 1, 0, 0, 0);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletPwdDialog$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
