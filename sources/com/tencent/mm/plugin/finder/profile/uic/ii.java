package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import com.tencent.mm.plugin.finder.feed.model.FinderProfileTingAudioListLoader;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class ii implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileTingAudioUIC f116938d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ki f116939e;

    public ii(FinderProfileTingAudioUIC finderProfileTingAudioUIC, ki kiVar) {
        this.f116938d = finderProfileTingAudioUIC;
        this.f116939e = kiVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/uic/FinderProfileTingAudioUIC$ViewActionCallback$updateState$1$4$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderProfileTingAudioListLoader finderProfileTingAudioListLoader = this.f116938d.f116551o;
        if (finderProfileTingAudioListLoader == null) {
            kotlin.jvm.internal.o.o("feedLoader");
            throw null;
        }
        finderProfileTingAudioListLoader.requestRefresh();
        ki kiVar = this.f116939e;
        WxRefreshLayout.y(kiVar.f124802d, false, 1, null);
        kiVar.b();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileTingAudioUIC$ViewActionCallback$updateState$1$4$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
