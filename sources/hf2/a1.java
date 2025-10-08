package hf2;

import com.tencent.mm.plugin.finder.view.tabcomp.FinderTabProvider;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class a1 extends FinderTabProvider {
    public a1(b1 b1Var) {
        setTabContainer(new z0(b1Var));
        setTabViewAction(new po2.y());
        setTabs(new ArrayList());
        setFragments(new ArrayList());
    }

    @Override // com.tencent.mm.plugin.finder.view.tabcomp.FinderTabProvider, com.tencent.mm.plugin.finder.view.tabcomp.IFinderTabProvider
    public boolean isDynamic() {
        return true;
    }
}
