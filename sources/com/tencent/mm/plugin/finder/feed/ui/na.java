package com.tencent.mm.plugin.finder.feed.ui;

import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class na implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveLotteryCreateUI f104561d;

    public na(FinderLiveLotteryCreateUI finderLiveLotteryCreateUI) {
        this.f104561d = finderLiveLotteryCreateUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        FinderLiveLotteryCreateUI finderLiveLotteryCreateUI = this.f104561d;
        finderLiveLotteryCreateUI.hideVKB();
        finderLiveLotteryCreateUI.finish();
        finderLiveLotteryCreateUI.overridePendingTransition(R.anim.f34573p, R.anim.f34724e1);
        return true;
    }
}
