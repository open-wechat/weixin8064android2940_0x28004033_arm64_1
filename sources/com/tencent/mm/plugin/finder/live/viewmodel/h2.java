package com.tencent.mm.plugin.finder.live.viewmodel;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class h2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ k2 f110677d;

    public h2(k2 k2Var) {
        this.f110677d = k2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/viewmodel/FinderGameProtocolUIC$initViews$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f110677d.getActivity().finish();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/viewmodel/FinderGameProtocolUIC$initViews$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
