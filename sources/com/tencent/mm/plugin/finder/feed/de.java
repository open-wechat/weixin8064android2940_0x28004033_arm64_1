package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import wq4.g40;
import wq4.h40;

/* loaded from: classes9.dex */
public final class de implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ze f100694d;

    public de(ze zeVar) {
        this.f100694d = zeVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        String string2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/FinderLiveConcertTicketUIC$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ze zeVar = this.f100694d;
        ze.B3(zeVar, !zeVar.N3());
        HashMap map = new HashMap();
        map.put("page_id", "1003");
        h40 h40Var = zeVar.T;
        String str = "";
        if (h40Var == null || (string = h40Var.getString(0)) == null) {
            string = "";
        }
        map.put("activityId", string);
        g40 g40Var = zeVar.U;
        if (g40Var != null && (string2 = g40Var.getString(0)) != null) {
            str = string2;
        }
        map.put("resource_id", str);
        map.put("enter_sence", zeVar.P);
        map.put("share_content_type", zeVar.N3() ? "1" : "2");
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa.j5((pp2.qa) mVarC, yc2.q1.L1, map, zeVar.Z, zeVar.f105402p0, null, null, false, 112, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/FinderLiveConcertTicketUIC$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
