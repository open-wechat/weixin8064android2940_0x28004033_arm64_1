package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import java.util.ArrayList;
import wq4.lx1;

/* loaded from: classes.dex */
public final class hb implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ wb f109996d;

    /* renamed from: e */
    public final /* synthetic */ lx1 f109997e;

    public hb(wb wbVar, lx1 lx1Var) {
        this.f109996d = wbVar;
        this.f109997e = lx1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddWidget$getItemView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        wb wbVar = this.f109996d;
        yk2.a aVar = wbVar.R;
        if (aVar != null) {
            yk2.a.p(aVar, this.f109997e, null, 2, null);
        }
        wbVar.g(true);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddWidget$getItemView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
