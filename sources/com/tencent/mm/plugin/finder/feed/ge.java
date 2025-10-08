package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import wq4.g40;
import wq4.h40;

/* loaded from: classes9.dex */
public final class ge implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ze f100942d;

    public ge(ze zeVar) {
        this.f100942d = zeVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        String string2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/FinderLiveConcertTicketUIC$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        HashMap map = new HashMap();
        map.put("page_id", "1003");
        ze zeVar = this.f100942d;
        g40 g40Var = zeVar.U;
        if (g40Var == null || (string = g40Var.getString(0)) == null) {
            string = "";
        }
        map.put("resource_id", string);
        h40 h40Var = zeVar.T;
        if (h40Var == null || (string2 = h40Var.getString(0)) == null) {
            string2 = "";
        }
        map.put("activityId", string2);
        map.put("enter_sence", zeVar.P);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa.j5((pp2.qa) mVarC, yc2.q1.M1, map, zeVar.Z, zeVar.f105402p0, null, null, false, 112, null);
        zeVar.S3();
        String str = zeVar.V;
        ((m70.g) ((n70.b0) bv4.n0.c(n70.b0.class))).aa(zeVar.getActivity(), str != null ? str : "", new sd(zeVar));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/FinderLiveConcertTicketUIC$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
