package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class ua0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ib0 f128003d;

    public ua0(ib0 ib0Var) {
        this.f128003d = ib0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/RingtoneSearchMainUIC$initSearchView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f128003d.onClickBackBtn(view);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/RingtoneSearchMainUIC$initSearchView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
