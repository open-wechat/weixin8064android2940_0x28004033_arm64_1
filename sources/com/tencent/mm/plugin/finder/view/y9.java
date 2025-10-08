package com.tencent.mm.plugin.finder.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class y9 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderGridGalleryView f125364d;

    public y9(FinderGridGalleryView finderGridGalleryView) {
        this.f125364d = finderGridGalleryView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderGridGalleryView$init$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o55.r rVar = this.f125364d.f123336o;
        if (rVar == null) {
            kotlin.jvm.internal.o.o("mediaTypePopupMenu");
            throw null;
        }
        rVar.m();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderGridGalleryView$init$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
