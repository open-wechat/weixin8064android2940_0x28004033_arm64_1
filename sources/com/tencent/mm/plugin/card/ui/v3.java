package com.tencent.mm.plugin.card.ui;

import android.view.View;
import java.util.ArrayList;
import tw4.d5;

/* loaded from: classes7.dex */
public class v3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x3 f89853d;

    public v3(x3 x3Var) {
        this.f89853d = x3Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/CardPopupWindow$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        x3 x3Var = this.f89853d;
        d5 d5Var = x3Var.f90061f;
        if (d5Var != null && d5Var.isShowing()) {
            x3Var.f90061f.dismiss();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/CardPopupWindow$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
