package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;
import wq4.ok1;

/* loaded from: classes3.dex */
public final class h20 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k20 f111951d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ok1 f111952e;

    public h20(k20 k20Var, ok1 ok1Var) {
        this.f111951d = k20Var;
        this.f111952e = ok1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorGameTeamWidget$showNewGuide$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_GAME_TEAM_JOIN_GUIDE_SHOW_BOOLEAN_SYNC, Boolean.TRUE);
        k20 k20Var = this.f111951d;
        ((zd2.v0) k20Var.f112264c.P0(zd2.v0.class)).L2 = true;
        k20Var.l();
        yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
        ok1 ok1Var = this.f111952e;
        p0Var.rd(k20Var.j(ok1Var != null ? ok1Var.getInteger(8) : 0, 18));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorGameTeamWidget$showNewGuide$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
