package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class h2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ l3 f106805d;

    public h2(l3 l3Var) {
        this.f106805d = l3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorAfterPlugin$prepareNoticePanel$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l3 l3Var = this.f106805d;
        l3Var.getClass();
        ld2.u.n(l3Var, null, null, new q1(l3Var, null), 3, null);
        yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
        String username = ((zd2.v0) l3Var.P0(zd2.v0.class)).f444185n;
        long j16 = ((zd2.x0) l3Var.P0(zd2.x0.class)).f444317q.getLong(0);
        p0Var.getClass();
        kotlin.jvm.internal.o.g(username, "username");
        HashMap map = new HashMap();
        map.put("finder_username", username);
        map.put("liveId", String.valueOf(j16));
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        yc2.q1 q1Var = yc2.q1.f434278c2;
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strC = fx1.b.c();
        if (strC == null) {
            strC = "";
        }
        pp2.qa.j5(qaVar, q1Var, map, strC, "1002", null, null, false, 112, null);
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "#reportLiveEndLiveCreateNextNoticeClick report23057, liveid = " + ((String) map.get("liveId")), null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorAfterPlugin$prepareNoticePanel$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
