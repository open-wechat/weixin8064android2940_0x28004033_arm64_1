package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class g60 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i60 f106713d;

    /* renamed from: e */
    public final /* synthetic */ qd2.f0 f106714e;

    public g60(i60 i60Var, qd2.f0 f0Var) {
        this.f106713d = i60Var;
        this.f106714e = f0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveRedPacketBubble$refreshBtnStatus$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i60 i60Var = this.f106713d;
        di5.l lVar = i60Var.f106963g;
        qd2.f0 f0Var = this.f106714e;
        if (lVar != null) {
            lVar.invoke(f0Var);
        }
        i60Var.a(f0Var);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveRedPacketBubble$refreshBtnStatus$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
