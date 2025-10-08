package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;
import wq4.ok1;

/* loaded from: classes3.dex */
public final class f20 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k20 f111752d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ok1 f111753e;

    public f20(k20 k20Var, ok1 ok1Var) {
        this.f111752d = k20Var;
        this.f111753e = ok1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorGameTeamWidget$showJoinGameGuide$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        k20 k20Var = this.f111752d;
        k20Var.l();
        ((zd2.v0) k20Var.f112264c.P0(zd2.v0.class)).L2 = true;
        yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
        ok1 ok1Var = this.f111753e;
        p0Var.rd(k20Var.j(ok1Var != null ? ok1Var.getInteger(8) : 0, 18));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorGameTeamWidget$showJoinGameGuide$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
