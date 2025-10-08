package com.tencent.mm.plugin.finder.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class f2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ l2 f124177d;

    public f2(l2 l2Var) {
        this.f124177d = l2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderBaseAdFeedbackWindow$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l2 l2Var = this.f124177d;
        di5.a aVar = l2Var.f124549p;
        if (aVar != null) {
            aVar.invoke();
        }
        l2Var.f124543j = 4;
        l2Var.dismiss();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderBaseAdFeedbackWindow$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
