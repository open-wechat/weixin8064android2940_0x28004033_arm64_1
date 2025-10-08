package com.tencent.mm.plugin.finder.live.viewmodel;

import android.view.View;
import java.util.ArrayList;
import pp2.qa;

/* loaded from: classes9.dex */
public final class y5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b6 f111072d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.v1 f111073e;

    public y5(b6 b6Var, com.tencent.mm.ui.widget.dialog.v1 v1Var) {
        this.f111072d = b6Var;
        this.f111073e = v1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/viewmodel/FinderLivePostSecurityUIC$dealWithNotice$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bv4.m mVarC = bv4.n0.c(qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.j5((qa) mVarC, yc2.q1.W1, this.f111072d.F3("168"), null, "168", null, null, false, 116, null);
        this.f111073e.o();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/viewmodel/FinderLivePostSecurityUIC$dealWithNotice$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
