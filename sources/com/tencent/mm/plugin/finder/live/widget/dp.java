package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class dp implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ep f111612d;

    public dp(ep epVar) {
        this.f111612d = epVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLivePostGameChoosePanel$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        lf0.g gVar = new lf0.g();
        gVar.o("type", 12);
        gVar.h("game_id", null);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        yc2.a1 a1Var = yc2.a1.f433727e;
        pp2.qa.wf(qaVar, 47L, gVar.toString(), null, 4, null);
        ep epVar = this.f111612d;
        String str = epVar.M;
        epVar.getClass();
        bv4.m mVarC2 = bv4.n0.c(yb0.q2.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        ((com.tencent.mm.plugin.webview.ui.tools.widget.m1) yb0.q2.Sc((yb0.q2) mVarC2, epVar.f111497e, str, null, new com.tencent.mm.plugin.webview.ui.tools.widget.n1(0.0f, 0.0f, null, false, false, 1, false, false, 1, false, false, 0, false, false, false, "#FFFFFF", false, 0, false, 2, false, 1539791, null), 4, null)).show();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLivePostGameChoosePanel$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
