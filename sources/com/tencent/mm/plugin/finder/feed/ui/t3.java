package com.tencent.mm.plugin.finder.feed.ui;

import android.view.MenuItem;

/* loaded from: classes2.dex */
public final class t3 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFriendLikeTimelineUI f104743d;

    public t3(FinderFriendLikeTimelineUI finderFriendLikeTimelineUI) {
        this.f104743d = finderFriendLikeTimelineUI;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 0) {
            FinderFriendLikeTimelineUI finderFriendLikeTimelineUI = this.f104743d;
            oq4.l.j(finderFriendLikeTimelineUI, "setting", ".ui.setting.SettingsPrivacyUI", finderFriendLikeTimelineUI.getIntent(), null);
        }
    }
}
