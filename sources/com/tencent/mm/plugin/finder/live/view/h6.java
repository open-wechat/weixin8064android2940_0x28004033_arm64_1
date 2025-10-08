package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class h6 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ n6 f109991d;

    public h6(n6 n6Var) {
        this.f109991d = n6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLiveFansClubAnnouncementVisibilityPanel$initContentView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f109991d.x(true);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLiveFansClubAnnouncementVisibilityPanel$initContentView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
