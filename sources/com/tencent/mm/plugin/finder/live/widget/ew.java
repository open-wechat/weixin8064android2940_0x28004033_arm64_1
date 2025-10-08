package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class ew implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ fw f111725d;

    public ew(fw fwVar) {
        this.f111725d = fwVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        com.tencent.mm.plugin.finder.live.plugin.t4 t4Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveSimplePostController$simpleCameraConfigView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        fw fwVar = this.f111725d;
        if (!((zd2.v0) fwVar.business(zd2.v0.class)).Y3() && (t4Var = (com.tencent.mm.plugin.finder.live.plugin.t4) fwVar.E3(com.tencent.mm.plugin.finder.live.plugin.t4.class)) != null) {
            t4Var.y1();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveSimplePostController$simpleCameraConfigView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
