package com.tencent.mm.plugin.ipcall.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class y1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f2 f134607d;

    public y1(f2 f2Var) {
        this.f134607d = f2Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ipcall/ui/IPCallFeedbackDialog$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        f2 f2Var = this.f134607d;
        f2Var.dismiss();
        zy2.c.a(-1, 1, -1, "", 0, -1, -1, f2Var.f134331e, f2Var.f134332f);
        ie0.a.h(this, "com/tencent/mm/plugin/ipcall/ui/IPCallFeedbackDialog$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
