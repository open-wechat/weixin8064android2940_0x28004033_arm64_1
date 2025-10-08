package com.tencent.mm.plugin.finder.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class t8 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderFeedLiveNoticeView f125050d;

    public t8(FinderFeedLiveNoticeView finderFeedLiveNoticeView) {
        this.f125050d = finderFeedLiveNoticeView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderFeedLiveNoticeView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderFeedLiveNoticeView.a(this.f125050d);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderFeedLiveNoticeView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
