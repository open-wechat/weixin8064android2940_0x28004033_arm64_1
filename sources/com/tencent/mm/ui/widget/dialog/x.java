package com.tencent.mm.ui.widget.dialog;

import android.content.DialogInterface;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class x implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f198648d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g0 f198649e;

    public x(g0 g0Var, a aVar) {
        this.f198649e = g0Var;
        this.f198648d = aVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/dialog/MMAlertDialog$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        DialogInterface.OnClickListener onClickListener = this.f198648d.F;
        g0 g0Var = this.f198649e;
        if (onClickListener != null) {
            onClickListener.onClick(g0Var, -2);
        }
        g0Var.cancel();
        ie0.a.h(this, "com/tencent/mm/ui/widget/dialog/MMAlertDialog$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
