package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class pd implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ de f117230d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sd f117231e;

    public pd(de deVar, sd sdVar) {
        this.f117230d = deVar;
        this.f117231e = sdVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/uic/FinderProfileQQMusicUIC$ViewActionCallback$updateState$1$4$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RefreshLoadMoreLayout refreshLoadMoreLayoutC3 = this.f117230d.C3();
        kotlin.jvm.internal.o.f(refreshLoadMoreLayoutC3, "access$getRlLayout(...)");
        RefreshLoadMoreLayout.T(refreshLoadMoreLayoutC3, 0, false, null, 7, null);
        this.f117231e.a();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileQQMusicUIC$ViewActionCallback$updateState$1$4$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
