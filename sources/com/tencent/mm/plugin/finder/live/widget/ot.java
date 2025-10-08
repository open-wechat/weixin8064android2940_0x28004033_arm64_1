package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import com.tencent.mm.plugin.finder.live.plugin.el0;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class ot implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ pt f112756d;

    public ot(pt ptVar) {
        this.f112756d = ptVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveRecommendVideoWidget$show$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        el0 el0Var = this.f112756d.f112864b;
        wd2.t5 t5Var = el0Var instanceof wd2.t5 ? (wd2.t5) el0Var : null;
        if (t5Var != null) {
            t5Var.l();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveRecommendVideoWidget$show$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
