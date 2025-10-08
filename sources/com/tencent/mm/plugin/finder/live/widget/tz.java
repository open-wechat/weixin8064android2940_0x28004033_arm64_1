package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class tz implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ b00 f113247d;

    /* renamed from: e */
    public final /* synthetic */ Context f113248e;

    public tz(b00 b00Var, Context context) {
        this.f113247d = b00Var;
        this.f113248e = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorGameTeamPaymentBottomPage$getView$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b00 b00Var = this.f113247d;
        if (b00Var.f111294p) {
            com.tencent.mm.plugin.finder.live.plugin.i iVar = b00Var.f111297s;
            if (iVar != null) {
                Context context = this.f113248e;
                i62.r rVar = new i62.r(((zd2.x0) iVar.P0(zd2.x0.class)).f444313m, ((zd2.x0) iVar.P0(zd2.x0.class)).f444317q.getLong(0), com.tencent.mm.protobuf.g.b(((zd2.x0) iVar.P0(zd2.x0.class)).f444314n), ((zd2.x0) iVar.P0(zd2.x0.class)).f444321u, 0, null, false, 112, null);
                qp2.j.r(rVar, context, null, 0L, 6, null);
                rVar.j().K(new sz(context, b00Var));
            }
        } else {
            b00.e(b00Var);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorGameTeamPaymentBottomPage$getView$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
