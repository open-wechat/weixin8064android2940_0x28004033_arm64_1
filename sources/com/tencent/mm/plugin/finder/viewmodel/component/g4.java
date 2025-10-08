package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class g4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderAtFeedManageUIC f126419d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i4 f126420e;

    public g4(FinderAtFeedManageUIC finderAtFeedManageUIC, i4 i4Var) {
        this.f126419d = finderAtFeedManageUIC;
        this.f126420e = i4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderAtFeedManageUIC$ViewActionCallback$updateState$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RefreshLoadMoreLayout refreshLoadMoreLayoutF3 = this.f126419d.F3();
        kotlin.jvm.internal.o.f(refreshLoadMoreLayoutF3, "access$getRlLayout(...)");
        RefreshLoadMoreLayout.T(refreshLoadMoreLayoutF3, 0, false, null, 7, null);
        this.f126420e.a();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderAtFeedManageUIC$ViewActionCallback$updateState$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
