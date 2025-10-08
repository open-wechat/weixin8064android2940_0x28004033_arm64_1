package com.tencent.mm.plugin.finder.live.viewmodel;

import android.view.View;
import java.util.ArrayList;
import wq4.hu1;

/* loaded from: classes.dex */
public final class p5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s5 f110873d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ hu1 f110874e;

    public p5(s5 s5Var, hu1 hu1Var) {
        this.f110873d = s5Var;
        this.f110874e = hu1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/viewmodel/FinderLivePostGroupVisibilityUIC$refreshGroupVisibility$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        s5 s5Var = this.f110873d;
        s5.N3(s5Var, 2);
        s5Var.O3(this.f110874e);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/viewmodel/FinderLivePostGroupVisibilityUIC$refreshGroupVisibility$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
