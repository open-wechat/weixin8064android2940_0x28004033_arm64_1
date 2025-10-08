package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class mb implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ wb f110132d;

    /* renamed from: e */
    public final /* synthetic */ int f110133e;

    public mb(wb wbVar, int i16) {
        this.f110132d = wbVar;
        this.f110133e = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddWidget$getItemView$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.l lVar = this.f110132d.T;
        if (lVar != null) {
            lVar.invoke(Integer.valueOf(this.f110133e));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddWidget$getItemView$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
