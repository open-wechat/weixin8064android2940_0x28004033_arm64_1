package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;
import wq4.al2;
import wq4.oj1;

/* loaded from: classes.dex */
public final class de implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ fe f111569d;

    public de(fe feVar) {
        this.f111569d = feVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveFansBuildWidget$initView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        fe feVar = this.f111569d;
        boolean z16 = false;
        feVar.S(false);
        String str = feVar.U;
        oj1 oj1Var = new oj1();
        oj1Var.set(0, str);
        new i62.e(1, oj1Var, (al2) null).j().K(new zd(feVar, str));
        zd2.v0 v0Var = (zd2.v0) qb2.nc.f334681a.i(zd2.v0.class);
        if (v0Var != null && v0Var.W4()) {
            z16 = true;
        }
        if (z16) {
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).Mb(yc2.i4.Q, "3", null);
        } else {
            yc2.h0 h0Var = (yc2.h0) bv4.n0.c(yc2.h0.class);
            yc2.a1 a1Var = yc2.a1.f433727e;
            h0Var.Na(27L, "3", null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansBuildWidget$initView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
