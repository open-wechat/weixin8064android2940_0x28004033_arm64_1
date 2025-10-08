package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class ye implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveFansClubTagWidget f113693d;

    public ye(FinderLiveFansClubTagWidget finderLiveFansClubTagWidget) {
        this.f113693d = finderLiveFansClubTagWidget;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveFansClubTagWidget$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderLiveFansClubTagWidget finderLiveFansClubTagWidget = this.f113693d;
        di5.p clickListener = finderLiveFansClubTagWidget.getClickListener();
        if (clickListener != null) {
            kotlin.jvm.internal.o.d(view);
            clickListener.invoke(view, Boolean.valueOf(finderLiveFansClubTagWidget.getHasJoinFansClub()));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansClubTagWidget$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
