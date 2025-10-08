package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.finder.view.drawer.FinderDraggableLayout;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class rm implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderHorizontalVideoDrawerUIC f127673d;

    public rm(FinderHorizontalVideoDrawerUIC finderHorizontalVideoDrawerUIC) {
        this.f127673d = finderHorizontalVideoDrawerUIC;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalVideoDrawerUIC$startVideoAnim$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderDraggableLayout.b(this.f127673d.D3(), false, null, false, null, 14, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalVideoDrawerUIC$startVideoAnim$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
