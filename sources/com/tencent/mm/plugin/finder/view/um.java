package com.tencent.mm.plugin.finder.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class um implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ wm f125143d;

    public um(wm wmVar) {
        this.f125143d = wmVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/GameTeamSelectCoinBottomPage$getView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f125143d.d();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/GameTeamSelectCoinBottomPage$getView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
