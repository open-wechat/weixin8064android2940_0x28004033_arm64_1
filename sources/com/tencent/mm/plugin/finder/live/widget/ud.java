package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ud implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.live.view.k0 f113301d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ vd f113302e;

    public ud(com.tencent.mm.plugin.finder.live.view.k0 k0Var, vd vdVar) {
        this.f113301d = k0Var;
        this.f113302e = vdVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveExceptionWidget$showContent$5$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = this.f113301d;
        kotlinx.coroutines.l.d(k0Var.getBuContext().f363005i, null, null, new td(k0Var, this.f113302e, null), 3, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveExceptionWidget$showContent$5$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
