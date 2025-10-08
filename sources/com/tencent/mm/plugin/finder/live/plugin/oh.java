package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class oh implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ di5.a f107729d;

    public oh(di5.a aVar) {
        this.f107729d = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveFollowGuidePlugin$showGuide$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f107729d.invoke();
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa.j5((pp2.qa) mVarC, yc2.q1.f434288g, null, null, null, null, null, false, 126, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveFollowGuidePlugin$showGuide$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
