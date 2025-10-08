package com.tencent.mm.plugin.ipcall.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class x1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f2 f134593d;

    public x1(f2 f2Var) {
        this.f134593d = f2Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ipcall/ui/IPCallFeedbackDialog$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        f2 f2Var = this.f134593d;
        if (view == f2Var.f134339p) {
            f2Var.d(1);
        } else if (view == f2Var.f134340q) {
            f2Var.d(2);
        } else if (view == f2Var.f134341r) {
            f2Var.d(3);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/ipcall/ui/IPCallFeedbackDialog$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
