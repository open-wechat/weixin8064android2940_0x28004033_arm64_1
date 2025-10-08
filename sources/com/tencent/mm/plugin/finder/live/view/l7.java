package com.tencent.mm.plugin.finder.live.view;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class l7 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveHonorView f110093d;

    /* renamed from: e */
    public final /* synthetic */ k0 f110094e;

    public l7(FinderLiveHonorView finderLiveHonorView, k0 k0Var) {
        this.f110093d = finderLiveHonorView;
        this.f110094e = k0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLiveHonorView$showView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderLiveHonorView finderLiveHonorView = this.f110093d;
        finderLiveHonorView.b();
        qb2.dd ddVarJ = qb2.nc.f334681a.j(this.f110094e);
        if (ddVarJ != null) {
            Context context = finderLiveHonorView.getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
            qb2.dd.i(ddVarJ, (Activity) context, false, 2, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLiveHonorView$showView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
