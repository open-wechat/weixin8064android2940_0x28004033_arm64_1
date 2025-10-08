package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class wm implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ an f105150d;

    public wm(an anVar) {
        this.f105150d = anVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/FinderPoiRelateUIContract$PoiRelateViewCallback$initBottomView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        an anVar = this.f105150d;
        if (anVar.B > 0) {
            anVar.getClass();
            ((rd5.t0) rd5.t0.f344539d).g(new um(anVar));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/FinderPoiRelateUIContract$PoiRelateViewCallback$initBottomView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
