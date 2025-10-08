package com.tencent.mm.ui.widget.dialog;

import android.content.DialogInterface;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class n implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f198518d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g0 f198519e;

    public n(g0 g0Var, a aVar) {
        this.f198519e = g0Var;
        this.f198518d = aVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/dialog/MMAlertDialog$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        DialogInterface.OnClickListener onClickListener = this.f198518d.I;
        g0 g0Var = this.f198519e;
        if (onClickListener != null) {
            onClickListener.onClick(g0Var, -1);
        }
        g0Var.dismiss();
        ie0.a.h(this, "com/tencent/mm/ui/widget/dialog/MMAlertDialog$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
