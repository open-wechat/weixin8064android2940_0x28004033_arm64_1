package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class b5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c5 f111314d;

    public b5(c5 c5Var) {
        this.f111314d = c5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorLuckyMoneyEntranceWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa.j5((pp2.qa) mVarC, yc2.q1.R, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434240f), null, null, null, null, false, 124, null);
        c5 c5Var = this.f111314d;
        y62.zn znVar = (y62.zn) c5Var.f111400e.T0(y62.zn.class);
        if (znVar != null) {
            znVar.P3();
        }
        xc2.e.b(xc2.e.f422337a, c5Var.f111405m, false, false, 6, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorLuckyMoneyEntranceWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
