package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class y20 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d30 f109077d;

    /* renamed from: e */
    public final /* synthetic */ qd2.d0 f109078e;

    public y20(d30 d30Var, qd2.d0 d0Var) {
        this.f109077d = d30Var;
        this.f109078e = d0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLivePlayListBubble$refreshView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d30 d30Var = this.f109077d;
        kotlinx.coroutines.l.d(d30Var.f106315e.f363005i, null, null, new x20(this.f109078e, d30Var, null), 3, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLivePlayListBubble$refreshView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
