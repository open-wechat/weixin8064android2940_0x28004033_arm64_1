package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import wq4.qx1;
import wq4.ym2;

/* loaded from: classes3.dex */
public final class yz implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i00 f109190d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qd2.y f109191e;

    public yz(i00 i00Var, qd2.y yVar) {
        this.f109190d = i00Var;
        this.f109191e = yVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveNoticeBubble$refreshView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i00 i00Var = this.f109190d;
        String str = i00Var.f106932i;
        StringBuilder sb6 = new StringBuilder("close promote, id:");
        qd2.y yVar = this.f109191e;
        sb6.append(yVar.f335646v.getString(4));
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        w62.c cVar = w62.c.f389175a;
        tb2.e eVar = i00Var.f106928e;
        String string = yVar.f335646v.getString(4);
        if (string == null) {
            string = "";
        }
        String str2 = string;
        ym2 ym2VarA = md2.o.a(yVar.f335646v);
        w62.c.c(cVar, eVar, 2, 1, str2, 0, ym2VarA != null ? ym2VarA.getString(1) : null, 0, 0, null, 0, o41.a.CTRL_INDEX, null);
        qb2.nc ncVar = qb2.nc.f334681a;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = qb2.nc.f334687d;
        if (k0Var != null) {
            aj0.b bVar = aj0.b.H2;
            Bundle bundle = new Bundle();
            qx1 qx1Var = new qx1();
            qx1Var.set(4, Long.valueOf(yVar.f335623d));
            qx1Var.set(0, 1);
            qx1Var.set(2, new com.tencent.mm.protobuf.g(yVar.f335646v.toByteArray()));
            bundle.putByteArray("PARAM_FINDER_LIVE_PROMOTE_DATA", qx1Var.toByteArray());
            k0Var.statusChange(bVar, bundle);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveNoticeBubble$refreshView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
