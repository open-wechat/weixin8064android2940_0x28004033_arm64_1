package com.tencent.mm.plugin.finder.profile;

import android.view.View;
import java.util.ArrayList;
import wq4.yw4;

/* loaded from: classes2.dex */
public final class y implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f117970d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ yw4 f117971e;

    public y(b0 b0Var, yw4 yw4Var) {
        this.f117970d = b0Var;
        this.f117971e = yw4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/FinderProfilePoiListView$PoiListAdapter$onBindViewHolder$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.l lVar = this.f117970d.f116398n;
        if (lVar != null) {
            lVar.invoke(this.f117971e);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/FinderProfilePoiListView$PoiListAdapter$onBindViewHolder$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
