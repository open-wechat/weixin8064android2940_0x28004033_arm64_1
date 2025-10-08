package com.tencent.mm.plugin.finder.feed.ui;

import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class kd implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveVoteHistoryUI f104480d;

    public kd(FinderLiveVoteHistoryUI finderLiveVoteHistoryUI) {
        this.f104480d = finderLiveVoteHistoryUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        FinderLiveVoteHistoryUI finderLiveVoteHistoryUI = this.f104480d;
        finderLiveVoteHistoryUI.finish();
        finderLiveVoteHistoryUI.overridePendingTransition(R.anim.p, R.anim.e1);
        return true;
    }
}
