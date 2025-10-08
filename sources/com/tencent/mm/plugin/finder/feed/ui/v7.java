package com.tencent.mm.plugin.finder.feed.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class v7 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveAnchorCreateVoteUI f104812d;

    public v7(FinderLiveAnchorCreateVoteUI finderLiveAnchorCreateVoteUI) {
        this.f104812d = finderLiveAnchorCreateVoteUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        FinderLiveAnchorCreateVoteUI finderLiveAnchorCreateVoteUI = this.f104812d;
        String stringExtra = finderLiveAnchorCreateVoteUI.getIntent().getStringExtra("finderlivecreateparamusername");
        ma5.g gVarJ = new bp2.c(stringExtra, null).j();
        gVarJ.K(new u7(finderLiveAnchorCreateVoteUI, stringExtra));
        gVarJ.m(finderLiveAnchorCreateVoteUI);
        return true;
    }
}
