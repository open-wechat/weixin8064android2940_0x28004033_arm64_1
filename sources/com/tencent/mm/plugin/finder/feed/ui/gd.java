package com.tencent.mm.plugin.finder.feed.ui;

import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class gd implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveVoteHistoryItemUI f104327d;

    public gd(FinderLiveVoteHistoryItemUI finderLiveVoteHistoryItemUI) {
        this.f104327d = finderLiveVoteHistoryItemUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        FinderLiveVoteHistoryItemUI finderLiveVoteHistoryItemUI = this.f104327d;
        finderLiveVoteHistoryItemUI.finish();
        finderLiveVoteHistoryItemUI.overridePendingTransition(R.anim.p, R.anim.e1);
        return true;
    }
}
