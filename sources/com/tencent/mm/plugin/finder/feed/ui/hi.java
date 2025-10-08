package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class hi implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderSelfFeedLikeListUI f104369d;

    public hi(FinderSelfFeedLikeListUI finderSelfFeedLikeListUI) {
        this.f104369d = finderSelfFeedLikeListUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderSelfFeedLikeListUI$initView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = FinderSelfFeedLikeListUI.C;
        this.f104369d.U6();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderSelfFeedLikeListUI$initView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
