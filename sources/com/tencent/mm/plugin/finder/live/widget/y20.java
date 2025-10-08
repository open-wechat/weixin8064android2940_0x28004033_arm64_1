package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class y20 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ b30 f113676d;

    public y20(b30 b30Var) {
        this.f113676d = b30Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorGiftWidget$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f113676d.t();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorGiftWidget$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
