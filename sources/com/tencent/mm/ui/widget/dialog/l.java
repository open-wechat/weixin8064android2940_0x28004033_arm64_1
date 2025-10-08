package com.tencent.mm.ui.widget.dialog;

import android.content.DialogInterface;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class l implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DialogInterface.OnClickListener f198505d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f198506e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g0 f198507f;

    public l(g0 g0Var, DialogInterface.OnClickListener onClickListener, boolean z16) {
        this.f198507f = g0Var;
        this.f198505d = onClickListener;
        this.f198506e = z16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/dialog/MMAlertDialog$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g0 g0Var = this.f198507f;
        DialogInterface.OnClickListener onClickListener = this.f198505d;
        if (onClickListener != null) {
            onClickListener.onClick(g0Var, -1);
        }
        if (this.f198506e) {
            g0Var.dismiss();
        }
        ie0.a.h(this, "com/tencent/mm/ui/widget/dialog/MMAlertDialog$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
