package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class v3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ t4 f108618d;

    /* renamed from: e */
    public final /* synthetic */ ViewGroup f108619e;

    public v3(t4 t4Var, ViewGroup viewGroup) {
        this.f108618d = t4Var;
        this.f108619e = viewGroup;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorCameraOptPanelPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        xc2.e eVar = xc2.e.f422337a;
        t4 t4Var = this.f108618d;
        xc2.e.b(eVar, t4Var.B1(), false, false, 6, null);
        t4Var.f108360r.animate().translationY(com.tencent.mm.ui.nk.b(r1.getContext()).y).setDuration(100L).setListener(new u3(t4Var, this.f108619e)).start();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorCameraOptPanelPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
