package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class mq implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nq f127119d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ cq f127120e;

    public mq(nq nqVar, cq cqVar) {
        this.f127119d = nqVar;
        this.f127120e = cqVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderLiveIncomeListUIC$showPendingBalance$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        nq.B3(this.f127119d, this.f127120e.f126013h);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderLiveIncomeListUIC$showPendingBalance$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
