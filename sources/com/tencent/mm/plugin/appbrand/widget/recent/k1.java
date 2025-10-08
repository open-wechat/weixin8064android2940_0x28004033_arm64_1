package com.tencent.mm.plugin.appbrand.widget.recent;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class k1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m1 f86731d;

    public k1(m1 m1Var, BaseAppBrandRecentView baseAppBrandRecentView) {
        this.f86731d = m1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/recent/BaseAppBrandRecentView$RecentViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        x xVar = (x) view.getTag();
        m1 m1Var = this.f86731d;
        m1Var.getAdapterPosition();
        xVar.getClass();
        if (m1Var.f86743m.getOnItemClickListener() != null) {
            h0 onItemClickListener = m1Var.f86743m.getOnItemClickListener();
            BaseAppBrandRecentView baseAppBrandRecentView = m1Var.f86743m;
            onItemClickListener.b(view, xVar, baseAppBrandRecentView.f86658j2, baseAppBrandRecentView.f86659k2);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/recent/BaseAppBrandRecentView$RecentViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
