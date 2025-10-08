package com.tencent.mm.plugin.finder.feed;

import android.app.Activity;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import java.util.HashMap;
import wq4.g40;
import wq4.h40;

/* loaded from: classes9.dex */
public final class we implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ze f105109d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderJumpInfo f105110e;

    public we(ze zeVar, FinderJumpInfo finderJumpInfo) {
        this.f105109d = zeVar;
        this.f105110e = finderJumpInfo;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        String string2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/FinderLiveConcertTicketUIC$showTicket$7$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bv4.m mVarC = bv4.n0.c(dz0.pa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        dz0.pa paVar = (dz0.pa) mVarC;
        ze zeVar = this.f105109d;
        Activity context = zeVar.getContext();
        FinderJumpInfo jumpInfo = this.f105110e;
        kotlin.jvm.internal.o.f(jumpInfo, "$jumpInfo");
        dz0.pa.Y6(paVar, context, jumpInfo, null, 0, null, 24, null);
        HashMap map = new HashMap();
        map.put("page_id", "1003");
        g40 g40Var = zeVar.U;
        String str = "";
        if (g40Var == null || (string = g40Var.getString(0)) == null) {
            string = "";
        }
        map.put("resource_id", string);
        h40 h40Var = zeVar.T;
        if (h40Var != null && (string2 = h40Var.getString(0)) != null) {
            str = string2;
        }
        map.put("activityId", str);
        map.put("enter_sence", zeVar.P);
        bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        pp2.qa.j5((pp2.qa) mVarC2, yc2.q1.P1, map, zeVar.Z, "311", null, null, false, 112, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/FinderLiveConcertTicketUIC$showTicket$7$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
