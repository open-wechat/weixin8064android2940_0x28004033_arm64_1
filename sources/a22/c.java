package a22;

import com.tencent.mm.plugin.finder.view.tabcomp.FinderTabProvider;
import java.util.LinkedList;
import po2.y;

/* loaded from: classes2.dex */
public final class c extends FinderTabProvider {
    public c(int i16) {
        setTabContainer(new b(i16));
        setTabViewAction(new y());
        setTabs(new LinkedList());
        setFragments(new LinkedList());
    }

    @Override // com.tencent.mm.plugin.finder.view.tabcomp.FinderTabProvider, com.tencent.mm.plugin.finder.view.tabcomp.IFinderTabProvider
    public boolean isDynamic() {
        return true;
    }
}
