package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Context;
import android.view.MenuItem;

/* loaded from: classes2.dex */
public final class q3 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderFriendLikeTimelineUI f104646d;

    public q3(FinderFriendLikeTimelineUI finderFriendLikeTimelineUI) {
        this.f104646d = finderFriendLikeTimelineUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        kotlin.jvm.internal.o.g(menuItem, "menuItem");
        int i16 = FinderFriendLikeTimelineUI.B;
        FinderFriendLikeTimelineUI finderFriendLikeTimelineUI = this.f104646d;
        finderFriendLikeTimelineUI.getClass();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) finderFriendLikeTimelineUI, 1, false);
        i1Var.f198461i = s3.f104711d;
        i1Var.f198469q = new t3(finderFriendLikeTimelineUI);
        i1Var.u();
        return true;
    }
}
