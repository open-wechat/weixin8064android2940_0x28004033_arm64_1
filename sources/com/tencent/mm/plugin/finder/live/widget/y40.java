package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;
import wq4.s62;

/* loaded from: classes.dex */
public final class y40 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ g50 f113679d;

    public y40(g50 g50Var) {
        this.f113679d = g50Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object objG;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLivingWhiteListPanel$refreshView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g50 g50Var = this.f113679d;
        String str = g50Var.I;
        StringBuilder sb6 = new StringBuilder("[confirmBtn-click] isPublic:");
        sb6.append(g50Var.f111879p0);
        sb6.append(", isChargeLive:");
        sb6.append(g50Var.R().d());
        sb6.append(", addVisibleList:");
        s62 s62Var = g50Var.Z;
        if (s62Var == null || (objG = ah0.b0.g(s62Var)) == null) {
            objG = "null";
        }
        sb6.append(objG);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        kotlinx.coroutines.x0 x0Var = g50Var.E;
        if (x0Var != null) {
            kotlinx.coroutines.l.d(x0Var, null, null, new x40(g50Var, null), 3, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLivingWhiteListPanel$refreshView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
