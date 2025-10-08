package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import com.tencent.mm.plugin.finder.feed.model.FinderProfileTingSongListLoader;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class nj implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yj f117179d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pj f117180e;

    public nj(yj yjVar, pj pjVar) {
        this.f117179d = yjVar;
        this.f117180e = pjVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/uic/FinderProfileTingSongListUIC$ViewActionCallback$updateState$1$4$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderProfileTingSongListLoader finderProfileTingSongListLoader = this.f117179d.f117533o;
        if (finderProfileTingSongListLoader == null) {
            kotlin.jvm.internal.o.o("feedLoader");
            throw null;
        }
        finderProfileTingSongListLoader.requestRefresh();
        pj pjVar = this.f117180e;
        WxRefreshLayout.y(pjVar.f124802d, false, 1, null);
        pjVar.b();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileTingSongListUIC$ViewActionCallback$updateState$1$4$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
