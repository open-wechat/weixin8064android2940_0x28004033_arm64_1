package com.tencent.mm.ui.widget.dialog;

import android.content.DialogInterface;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class o implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f198527d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g0 f198528e;

    public o(g0 g0Var, a aVar) {
        this.f198528e = g0Var;
        this.f198527d = aVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/dialog/MMAlertDialog$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        DialogInterface.OnClickListener onClickListener = this.f198527d.f198314J;
        g0 g0Var = this.f198528e;
        if (onClickListener != null) {
            onClickListener.onClick(g0Var, -2);
        }
        g0Var.dismiss();
        ie0.a.h(this, "com/tencent/mm/ui/widget/dialog/MMAlertDialog$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
