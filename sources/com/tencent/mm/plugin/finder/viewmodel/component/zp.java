package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.fragment.FinderLikeFeedGridFragment;
import com.tencent.mm.plugin.finder.view.tabcomp.IFinderTabProvider;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class zp implements IFinderTabProvider {
    @Override // com.tencent.mm.plugin.finder.view.tabcomp.IFinderTabProvider
    public List fragments() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new FinderLikeFeedGridFragment());
        return arrayList;
    }

    @Override // com.tencent.mm.plugin.finder.view.tabcomp.IFinderTabProvider
    public boolean isDynamic() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.view.tabcomp.IFinderTabProvider
    public po2.a0 tabContainer() {
        return new po2.j();
    }

    @Override // com.tencent.mm.plugin.finder.view.tabcomp.IFinderTabProvider
    public po2.z tabViewAction() {
        return new po2.y();
    }

    @Override // com.tencent.mm.plugin.finder.view.tabcomp.IFinderTabProvider
    public List tabs() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new po2.k(R.string.f6j));
        return arrayList;
    }
}
