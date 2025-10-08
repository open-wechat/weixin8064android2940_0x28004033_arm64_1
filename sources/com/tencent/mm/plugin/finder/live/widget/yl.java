package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class yl implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveLocSingleTagLayout f113709d;

    public yl(FinderLiveLocSingleTagLayout finderLiveLocSingleTagLayout) {
        this.f113709d = finderLiveLocSingleTagLayout;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveLocSingleTagLayout$updateTagView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderLiveLocSingleTagLayout finderLiveLocSingleTagLayout = this.f113709d;
        int iIndexOfChild = finderLiveLocSingleTagLayout.indexOfChild(view);
        xl onTagClickListener = finderLiveLocSingleTagLayout.getOnTagClickListener();
        if (onTagClickListener != null) {
            onTagClickListener.a(iIndexOfChild);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveLocSingleTagLayout$updateTagView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
