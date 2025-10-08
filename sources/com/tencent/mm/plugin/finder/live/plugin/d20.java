package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import wq4.qx1;

/* loaded from: classes.dex */
public final class d20 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qd2.b0 f106311d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g20 f106312e;

    public d20(qd2.b0 b0Var, g20 g20Var) {
        this.f106311d = b0Var;
        this.f106312e = g20Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveOtherBubble$refreshView$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        qd2.b0 b0Var = this.f106311d;
        Integer numG = b0Var.g();
        g20 g20Var = this.f106312e;
        if (numG != null) {
            int iIntValue = numG.intValue();
            w62.c cVar = w62.c.f389175a;
            tb2.e eVar = g20Var.f106698e;
            String jump_id = b0Var.f335569v.getJump_id();
            if (jump_id == null) {
                jump_id = "";
            }
            w62.c.c(cVar, eVar, 2, iIntValue, jump_id, 0, null, 0, 0, null, 0, 1008, null);
        }
        com.tencent.mm.sdk.platformtools.m2.j(g20Var.f106701h, "close promote", null);
        aj0.c cVar2 = g20Var.f106699f;
        aj0.b bVar = aj0.b.H2;
        Bundle bundle = new Bundle();
        qx1 qx1Var = new qx1();
        qx1Var.set(4, Long.valueOf(b0Var.f335623d));
        qx1Var.set(0, Integer.valueOf(b0Var.f335570w));
        qx1Var.set(2, new com.tencent.mm.protobuf.g(b0Var.f335569v.toByteArray()));
        bundle.putByteArray("PARAM_FINDER_LIVE_PROMOTE_DATA", qx1Var.toByteArray());
        cVar2.statusChange(bVar, bundle);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveOtherBubble$refreshView$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
