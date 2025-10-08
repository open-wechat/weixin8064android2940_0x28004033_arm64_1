package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;

/* loaded from: classes.dex */
public final class y8 implements y45.u1 {

    /* renamed from: a */
    public final /* synthetic */ FinderLiveNewFansClubAnnouncementView f110414a;

    /* renamed from: b */
    public final /* synthetic */ Context f110415b;

    public y8(FinderLiveNewFansClubAnnouncementView finderLiveNewFansClubAnnouncementView, Context context) {
        this.f110414a = finderLiveNewFansClubAnnouncementView;
        this.f110415b = context;
    }

    @Override // y45.u1
    public final void onStatusChange(boolean z16) {
        FinderLiveNewFansClubAnnouncementView finderLiveNewFansClubAnnouncementView = this.f110414a;
        if (!z16) {
            kotlinx.coroutines.l.d(us4.m.a(finderLiveNewFansClubAnnouncementView), null, null, new x8(this.f110415b, finderLiveNewFansClubAnnouncementView, null), 3, null);
            return;
        }
        di5.a showEditPanel = finderLiveNewFansClubAnnouncementView.getShowEditPanel();
        if (showEditPanel != null) {
            showEditPanel.invoke();
        }
    }
}
