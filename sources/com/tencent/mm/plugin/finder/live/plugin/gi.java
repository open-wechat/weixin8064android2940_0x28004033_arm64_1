package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import wq4.nx2;

/* loaded from: classes3.dex */
public final class gi implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ki f106752d;

    /* renamed from: e */
    public final /* synthetic */ qd2.u f106753e;

    public gi(ki kiVar, qd2.u uVar) {
        this.f106752d = kiVar;
        this.f106753e = uVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        v40 v40Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveGamePromoteBubble$refreshView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ki kiVar = this.f106752d;
        int i16 = kiVar.f107174d.getResources().getConfiguration().orientation;
        qd2.u uVar = this.f106753e;
        if (i16 == 2) {
            aj0.c cVar = kiVar.f107176f;
            com.tencent.mm.plugin.finder.live.view.k0 k0Var = cVar instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) cVar : null;
            if (k0Var != null && (v40Var = (v40) k0Var.getPlugin(v40.class)) != null) {
                String str = kiVar.f107179i;
                Bundle bundle = new Bundle();
                bundle.putByteArray(kiVar.f107180m, uVar.f335638v.toByteArray());
                v40Var.n1(str, bundle);
            }
        } else {
            nx2 nx2Var = uVar.f335638v;
            kiVar.getClass();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGamePromoteBubble$refreshView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
