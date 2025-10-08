package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import java.util.ArrayList;
import wq4.w15;

/* loaded from: classes.dex */
public final class ib implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ wb f110029d;

    /* renamed from: e */
    public final /* synthetic */ w15 f110030e;

    public ib(wb wbVar, w15 w15Var) {
        this.f110029d = wbVar;
        this.f110030e = w15Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddWidget$getItemView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w15 w15Var = this.f110030e;
        if (w15Var == null || (string = w15Var.getString(0)) == null) {
            string = "";
        }
        wb.Q(this.f110029d, string);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddWidget$getItemView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
