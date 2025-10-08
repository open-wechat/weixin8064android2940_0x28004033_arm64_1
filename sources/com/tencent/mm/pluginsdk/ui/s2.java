package com.tencent.mm.pluginsdk.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class s2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ u2 f180650d;

    public s2(u2 u2Var) {
        this.f180650d = u2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/QBHalfBottomDialog$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f180650d.f181562g.z();
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/QBHalfBottomDialog$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
