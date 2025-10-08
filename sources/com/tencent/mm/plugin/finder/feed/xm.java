package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class xm implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ an f105225d;

    public xm(an anVar) {
        this.f105225d = anVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/FinderPoiRelateUIContract$PoiRelateViewCallback$initHeader$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f105225d.Q();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/FinderPoiRelateUIContract$PoiRelateViewCallback$initHeader$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
