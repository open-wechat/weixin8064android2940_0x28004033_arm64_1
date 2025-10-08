package sj2;

import com.tencent.mm.plugin.finder.view.tabcomp.FinderTabProvider;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class a extends FinderTabProvider {
    public a(f fVar) {
        setTabContainer(new c(fVar));
        setTabViewAction(new d());
        setTabs(new LinkedList());
        setFragments(new LinkedList());
    }

    @Override // com.tencent.mm.plugin.finder.view.tabcomp.FinderTabProvider, com.tencent.mm.plugin.finder.view.tabcomp.IFinderTabProvider
    public boolean isDynamic() {
        return true;
    }
}
