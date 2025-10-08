package com.tencent.mm.plugin.finder.search;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class p1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderFeedSearchUI f118369d;

    public p1(FinderFeedSearchUI finderFeedSearchUI) {
        this.f118369d = finderFeedSearchUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/search/FinderFeedSearchUI$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f118369d.onBackPressed();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/search/FinderFeedSearchUI$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
