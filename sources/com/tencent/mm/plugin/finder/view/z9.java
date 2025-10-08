package com.tencent.mm.plugin.finder.view;

import android.view.View;
import android.widget.AdapterView;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class z9 implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderGridGalleryView f125421d;

    public z9(FinderGridGalleryView finderGridGalleryView) {
        this.f125421d = finderGridGalleryView;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderGridGalleryView$init$5", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        int i17 = FinderGridGalleryView.f123327t;
        this.f125421d.getClass();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderGridGalleryView$init$5", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
