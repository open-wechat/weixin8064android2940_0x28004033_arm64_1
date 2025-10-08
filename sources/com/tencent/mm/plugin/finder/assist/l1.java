package com.tencent.mm.plugin.finder.assist;

import android.content.DialogInterface;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class l1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f96856d;

    /* renamed from: e */
    public final /* synthetic */ DialogInterface.OnClickListener f96857e;

    public l1(com.tencent.mm.ui.widget.dialog.i1 i1Var, DialogInterface.OnClickListener onClickListener) {
        this.f96856d = i1Var;
        this.f96857e = onClickListener;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/assist/FinderBottomDialogHelper$Companion$showConfirmDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f96856d.t();
        DialogInterface.OnClickListener onClickListener = this.f96857e;
        if (onClickListener != null) {
            onClickListener.onClick(null, -1);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/assist/FinderBottomDialogHelper$Companion$showConfirmDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
