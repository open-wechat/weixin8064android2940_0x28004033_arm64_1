package com.tencent.mm.plugin.finder.drama.detail;

import com.tencent.mm.plugin.finder.view.tabcomp.FinderTabProvider;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class j extends FinderTabProvider {
    public j(FinderNativeDramaDetailTabUIC finderNativeDramaDetailTabUIC) {
        setTabContainer(new k(finderNativeDramaDetailTabUIC));
        setTabViewAction(new sj2.d());
        setTabs(new LinkedList());
        setFragments(new LinkedList());
    }

    @Override // com.tencent.mm.plugin.finder.view.tabcomp.FinderTabProvider, com.tencent.mm.plugin.finder.view.tabcomp.IFinderTabProvider
    public boolean isDynamic() {
        return true;
    }
}
