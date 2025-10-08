package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class cb implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ wb f109834d;

    /* renamed from: e */
    public final /* synthetic */ int f109835e;

    public cb(wb wbVar, int i16) {
        this.f109834d = wbVar;
        this.f109835e = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddWidget$getItemView$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.p pVar = this.f109834d.W;
        if (pVar != null) {
            pVar.invoke(15, Integer.valueOf(this.f109835e));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddWidget$getItemView$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
