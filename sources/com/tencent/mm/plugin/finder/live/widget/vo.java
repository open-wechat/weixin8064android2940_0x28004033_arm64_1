package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;
import wq4.zw2;

/* loaded from: classes.dex */
public final class vo implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ zw2 f113458d;

    /* renamed from: e */
    public final /* synthetic */ ep f113459e;

    public vo(zw2 zw2Var, ep epVar) {
        this.f113458d = zw2Var;
        this.f113459e = epVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        n82.b viewScope;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLivePostGameChoosePanel$CustomFragmentPagerAdapter$RecyclerAdapter$onBindViewHolder$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        qb2.nc ncVar = qb2.nc.f334681a;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = qb2.nc.f334687d;
        zw2 zw2Var = this.f113458d;
        if (k0Var != null && (viewScope = k0Var.getViewScope()) != null) {
            kotlinx.coroutines.l.d(viewScope, null, null, new uo(this.f113459e, zw2Var, null), 3, null);
        }
        int integer = zw2Var.getInteger(13);
        com.tencent.mm.plugin.finder.assist.x2 x2Var = com.tencent.mm.plugin.finder.assist.x2.f97169a;
        if (integer == 1) {
            x2Var.g(2, zw2Var.getString(0));
        } else if (com.tencent.mm.plugin.finder.assist.x2.f97170b == 18) {
            x2Var.b(3);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLivePostGameChoosePanel$CustomFragmentPagerAdapter$RecyclerAdapter$onBindViewHolder$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
