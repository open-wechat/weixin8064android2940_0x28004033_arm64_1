package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class z8 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveNewFansClubAnnouncementView f110449d;

    public z8(FinderLiveNewFansClubAnnouncementView finderLiveNewFansClubAnnouncementView) {
        this.f110449d = finderLiveNewFansClubAnnouncementView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLiveNewFansClubAnnouncementView$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.a showEditPanel = this.f110449d.getShowEditPanel();
        if (showEditPanel != null) {
            showEditPanel.invoke();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLiveNewFansClubAnnouncementView$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
