package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class hm implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ View f126575d;

    /* renamed from: e */
    public final /* synthetic */ c75.s0 f126576e;

    /* renamed from: f */
    public final /* synthetic */ FinderHorizontalVideoDrawerUIC f126577f;

    public hm(View view, c75.s0 s0Var, FinderHorizontalVideoDrawerUIC finderHorizontalVideoDrawerUIC) {
        this.f126575d = view;
        this.f126576e = s0Var;
        this.f126577f = finderHorizontalVideoDrawerUIC;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalVideoDrawerUIC$applyShrinkOpLayout$refreshShare$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View view2 = this.f126575d;
        view2.performClick();
        view2.post(new gm(this.f126576e, this.f126577f));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalVideoDrawerUIC$applyShrinkOpLayout$refreshShare$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
