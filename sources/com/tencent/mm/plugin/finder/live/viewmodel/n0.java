package com.tencent.mm.plugin.finder.live.viewmodel;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class n0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ a1 f110809d;

    public n0(a1 a1Var) {
        this.f110809d = a1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/viewmodel/FinderGameLivePostUIC$initView$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f110809d.getActivity().finish();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/viewmodel/FinderGameLivePostUIC$initView$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
