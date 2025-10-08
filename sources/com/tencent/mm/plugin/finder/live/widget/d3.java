package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;
import wq4.ls5;

/* loaded from: classes3.dex */
public final class d3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ f3 f111527d;

    /* renamed from: e */
    public final /* synthetic */ ls5 f111528e;

    public d3(f3 f3Var, ls5 ls5Var) {
        this.f111527d = f3Var;
        this.f111528e = ls5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveAfterRecommendProductWidget$showDetailInfo$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        f3.a(this.f111527d, this.f111528e);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAfterRecommendProductWidget$showDetailInfo$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
