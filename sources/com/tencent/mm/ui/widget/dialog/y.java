package com.tencent.mm.ui.widget.dialog;

import android.content.DialogInterface;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class y implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f198655d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g0 f198656e;

    public y(g0 g0Var, a aVar) {
        this.f198656e = g0Var;
        this.f198655d = aVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/dialog/MMAlertDialog$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a aVar = this.f198655d;
        DialogInterface.OnClickListener onClickListener = aVar.E;
        g0 g0Var = this.f198656e;
        if (onClickListener != null) {
            onClickListener.onClick(g0Var, -1);
        }
        if (aVar.Z) {
            g0Var.dismiss();
        }
        ie0.a.h(this, "com/tencent/mm/ui/widget/dialog/MMAlertDialog$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
