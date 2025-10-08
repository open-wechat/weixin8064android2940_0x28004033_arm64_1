package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class n20 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ x20 f112574d;

    public n20(x20 x20Var) {
        this.f112574d = x20Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorGameTogetherWidget$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o82.b bVar = ((zd2.v0) this.f112574d.f113594c.P0(zd2.v0.class)).f444142e6;
        boolean z16 = !bVar.f317308d;
        bVar.f317308d = z16;
        bVar.postValue(Boolean.valueOf(z16));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorGameTogetherWidget$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
