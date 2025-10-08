package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class i4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileFeedUIC f116907d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l4 f116908e;

    public i4(FinderProfileFeedUIC finderProfileFeedUIC, l4 l4Var) {
        this.f116907d = finderProfileFeedUIC;
        this.f116908e = l4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/uic/FinderProfileFeedUIC$ViewActionCallback$updateState$1$4$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f116907d.getFeedLoader().requestRefresh();
        l4 l4Var = this.f116908e;
        WxRefreshLayout.y(l4Var.f124802d, false, 1, null);
        l4Var.b();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileFeedUIC$ViewActionCallback$updateState$1$4$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
