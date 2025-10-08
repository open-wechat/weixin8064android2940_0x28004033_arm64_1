package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import java.util.ArrayList;
import wq4.lx1;

/* loaded from: classes.dex */
public final class pb implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ wb f110220d;

    /* renamed from: e */
    public final /* synthetic */ lx1 f110221e;

    public pb(wb wbVar, lx1 lx1Var) {
        this.f110220d = wbVar;
        this.f110221e = lx1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddWidget$getItemView$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        wb wbVar = this.f110220d;
        yk2.a aVar = wbVar.R;
        if (aVar != null) {
            aVar.c3(this.f110221e, new ob(wbVar));
        }
        wbVar.g(true);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddWidget$getItemView$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
