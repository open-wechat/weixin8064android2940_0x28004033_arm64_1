package sj2;

import com.tencent.mm.plugin.finder.view.tabcomp.FinderTabProvider;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class g extends FinderTabProvider {
    public g() {
        setTabContainer(new i());
        setTabViewAction(new j());
        setTabs(new LinkedList());
        setFragments(new LinkedList());
    }

    @Override // com.tencent.mm.plugin.finder.view.tabcomp.FinderTabProvider, com.tencent.mm.plugin.finder.view.tabcomp.IFinderTabProvider
    public boolean isDynamic() {
        return true;
    }
}
