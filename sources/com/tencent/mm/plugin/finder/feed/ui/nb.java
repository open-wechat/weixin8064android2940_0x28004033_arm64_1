package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class nb implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderLivePostSelectContactUI f104562d;

    public nb(FinderLivePostSelectContactUI finderLivePostSelectContactUI) {
        this.f104562d = finderLivePostSelectContactUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderLivePostSelectContactUI finderLivePostSelectContactUI = this.f104562d;
        finderLivePostSelectContactUI.onBackPressed();
        finderLivePostSelectContactUI.getClass();
        finderLivePostSelectContactUI.overridePendingTransition(R.anim.p, R.anim.e1);
    }
}
