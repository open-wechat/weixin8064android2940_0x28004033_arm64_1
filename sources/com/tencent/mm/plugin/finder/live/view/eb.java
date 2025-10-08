package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class eb implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ wb f109916d;

    /* renamed from: e */
    public final /* synthetic */ int f109917e;

    public eb(wb wbVar, int i16) {
        this.f109916d = wbVar;
        this.f109917e = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddWidget$getItemView$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.p pVar = this.f109916d.W;
        if (pVar != null) {
            pVar.invoke(19, Integer.valueOf(this.f109917e));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddWidget$getItemView$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
