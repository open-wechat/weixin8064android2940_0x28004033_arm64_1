package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class oi0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ si0 f107733d;

    public oi0(si0 si0Var) {
        this.f107733d = si0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorVRBubblePlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f107733d.s1();
        yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
        yc2.g4[] g4VarArr = yc2.g4.f433900d;
        p0Var.gf(String.valueOf(4));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorVRBubblePlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
