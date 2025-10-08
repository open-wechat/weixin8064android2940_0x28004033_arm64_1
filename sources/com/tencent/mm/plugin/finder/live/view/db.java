package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class db implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ wb f109874d;

    /* renamed from: e */
    public final /* synthetic */ int f109875e;

    public db(wb wbVar, int i16) {
        this.f109874d = wbVar;
        this.f109875e = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddWidget$getItemView$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.p pVar = this.f109874d.W;
        if (pVar != null) {
            pVar.invoke(999, Integer.valueOf(this.f109875e));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddWidget$getItemView$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
