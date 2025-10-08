package com.tencent.mm.ui.contact;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class o8 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ r8 f194133d;

    public o8(r8 r8Var) {
        this.f194133d = r8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/RecentForwardConverter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t8 t8Var = this.f194133d.f194211e;
        if (t8Var != null) {
            t8Var.onFinish();
        }
        ie0.a.h(this, "com/tencent/mm/ui/contact/RecentForwardConverter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
