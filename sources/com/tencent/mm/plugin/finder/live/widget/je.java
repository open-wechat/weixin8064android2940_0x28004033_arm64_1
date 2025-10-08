package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class je implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ re f112183d;

    public je(re reVar) {
        this.f112183d = reVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        n82.b viewScope;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveFansClubAnnouncementEditPanel$initContentView$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        re reVar = this.f112183d;
        reVar.getClass();
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = qb2.nc.f334687d;
        if (k0Var != null && (viewScope = k0Var.getViewScope()) != null) {
            kotlinx.coroutines.l.d(viewScope, kotlinx.coroutines.p1.f293216c, null, new qe(context, reVar, null), 2, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansClubAnnouncementEditPanel$initContentView$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
