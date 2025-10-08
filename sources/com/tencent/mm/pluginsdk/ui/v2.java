package com.tencent.mm.pluginsdk.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class v2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ x2 f181568d;

    public v2(x2 x2Var) {
        this.f181568d = x2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/QBMoreFileHalfBottomDialog$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f181568d.f181635h.z();
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/QBMoreFileHalfBottomDialog$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
