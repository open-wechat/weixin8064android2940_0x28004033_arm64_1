package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class ec implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ic f111670d;

    /* renamed from: e */
    public final /* synthetic */ View f111671e;

    public ec(ic icVar, View view) {
        this.f111670d = icVar;
        this.f111671e = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveCommonGuideWidget$showWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ic icVar = this.f111670d;
        icVar.f112073c.dismiss();
        kotlinx.coroutines.q2 q2Var = icVar.f112077g;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        this.f111671e.performClick();
        icVar.f112071a.f111326d.invoke();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveCommonGuideWidget$showWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
