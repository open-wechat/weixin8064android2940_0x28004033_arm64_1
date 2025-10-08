package com.tencent.mm.plugin.appbrand.widget.recent;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class l1 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m1 f86735d;

    public l1(m1 m1Var, BaseAppBrandRecentView baseAppBrandRecentView) {
        this.f86735d = m1Var;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/recent/BaseAppBrandRecentView$RecentViewHolder$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        x xVar = (x) view.getTag();
        m1 m1Var = this.f86735d;
        m1Var.getAdapterPosition();
        xVar.getClass();
        if (m1Var.f86743m.getOnItemClickListener() != null) {
            h0 onItemClickListener = m1Var.f86743m.getOnItemClickListener();
            BaseAppBrandRecentView baseAppBrandRecentView = m1Var.f86743m;
            onItemClickListener.a(view, xVar, baseAppBrandRecentView.f86658j2, baseAppBrandRecentView.f86659k2);
        }
        m1Var.f86743m.f86660l2 = true;
        ie0.a.i(true, this, "com/tencent/mm/plugin/appbrand/widget/recent/BaseAppBrandRecentView$RecentViewHolder$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
