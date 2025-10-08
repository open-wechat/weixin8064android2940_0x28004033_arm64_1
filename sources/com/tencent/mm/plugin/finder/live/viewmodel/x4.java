package com.tencent.mm.plugin.finder.live.viewmodel;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class x4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i5 f111055d;

    public x4(i5 i5Var) {
        this.f111055d = i5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/viewmodel/FinderLivePostEditDescUIC$initOuterDescEt$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f111055d.P3(0);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/viewmodel/FinderLivePostEditDescUIC$initOuterDescEt$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
