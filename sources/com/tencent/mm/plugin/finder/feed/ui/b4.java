package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class b4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderGallerySearchUI f103958d;

    public b4(FinderGallerySearchUI finderGallerySearchUI) {
        this.f103958d = finderGallerySearchUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderGallerySearchUI$initSearchView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f103958d.onClickBackBtn(view);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderGallerySearchUI$initSearchView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
