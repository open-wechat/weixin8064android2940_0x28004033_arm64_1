package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class gq implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nq f126476d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ cq f126477e;

    public gq(nq nqVar, cq cqVar) {
        this.f126476d = nqVar;
        this.f126477e = cqVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderLiveIncomeListUIC$initData$3$getItemConvert$1$onBindViewHolder$8$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        nq.B3(this.f126476d, this.f126477e.f126013h);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderLiveIncomeListUIC$initData$3$getItemConvert$1$onBindViewHolder$8$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
