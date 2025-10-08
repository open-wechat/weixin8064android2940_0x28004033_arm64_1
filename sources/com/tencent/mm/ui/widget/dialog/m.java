package com.tencent.mm.ui.widget.dialog;

import android.content.DialogInterface;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class m implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DialogInterface.OnClickListener f198510d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f198511e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g0 f198512f;

    public m(g0 g0Var, DialogInterface.OnClickListener onClickListener, boolean z16) {
        this.f198512f = g0Var;
        this.f198510d = onClickListener;
        this.f198511e = z16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/dialog/MMAlertDialog$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g0 g0Var = this.f198512f;
        DialogInterface.OnClickListener onClickListener = this.f198510d;
        if (onClickListener != null) {
            onClickListener.onClick(g0Var, -2);
        }
        if (this.f198511e) {
            g0Var.cancel();
        }
        ie0.a.h(this, "com/tencent/mm/ui/widget/dialog/MMAlertDialog$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
