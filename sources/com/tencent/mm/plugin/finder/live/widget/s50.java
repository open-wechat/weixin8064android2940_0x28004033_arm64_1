package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import wq4.jq1;
import wq4.th1;

/* loaded from: classes3.dex */
public final class s50 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ v50 f113120d;

    /* renamed from: e */
    public final /* synthetic */ jq1 f113121e;

    public s50(v50 v50Var, jq1 jq1Var) {
        this.f113120d = v50Var;
        this.f113121e = jq1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String username;
        FinderContact finderContact;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/SingerListAdapter$SingerViewHolder$onBind$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC;
        yc2.q3 q3Var = yc2.q3.N2;
        lf0.g gVar = new lf0.g();
        gVar.h("type", "2");
        jq1 jq1Var = this.f113121e;
        th1 th1Var = jq1Var.f402618d;
        if (th1Var == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null || (username = finderContact.getUsername()) == null) {
            username = "";
        }
        gVar.h("rank_username", username);
        yc2.p0.Ma(p0Var, q3Var, gVar.toString(), 0L, null, null, null, null, null, 252, null);
        di5.l lVar = this.f113120d.f113393g;
        if (lVar != null) {
            th1 live_contact = jq1Var.f402618d;
            kotlin.jvm.internal.o.f(live_contact, "live_contact");
            lVar.invoke(live_contact);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/SingerListAdapter$SingerViewHolder$onBind$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
