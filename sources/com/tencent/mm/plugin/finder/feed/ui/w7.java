package com.tencent.mm.plugin.finder.feed.ui;

import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class w7 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveAnchorCreateVoteUI f104848d;

    public w7(FinderLiveAnchorCreateVoteUI finderLiveAnchorCreateVoteUI) {
        this.f104848d = finderLiveAnchorCreateVoteUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        FinderLiveAnchorCreateVoteUI finderLiveAnchorCreateVoteUI = this.f104848d;
        finderLiveAnchorCreateVoteUI.hideVKB();
        finderLiveAnchorCreateVoteUI.finish();
        finderLiveAnchorCreateVoteUI.overridePendingTransition(R.anim.p, R.anim.e1);
        return true;
    }
}
