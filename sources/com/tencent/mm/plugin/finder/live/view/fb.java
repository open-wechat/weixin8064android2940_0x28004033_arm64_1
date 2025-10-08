package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class fb implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ wb f109948d;

    /* renamed from: e */
    public final /* synthetic */ int f109949e;

    public fb(wb wbVar, int i16) {
        this.f109948d = wbVar;
        this.f109949e = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddWidget$getItemView$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.p pVar = this.f109948d.W;
        if (pVar != null) {
            pVar.invoke(18, Integer.valueOf(this.f109949e));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddWidget$getItemView$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
