package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class z20 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t40 f128446d;

    public z20(t40 t40Var) {
        this.f128446d = t40Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$initView$16", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t40.B3(this.f128446d);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$initView$16", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
