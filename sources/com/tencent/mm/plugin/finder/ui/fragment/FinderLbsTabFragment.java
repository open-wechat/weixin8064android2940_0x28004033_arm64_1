package com.tencent.mm.plugin.finder.ui.fragment;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.js;
import com.tencent.mm.plugin.finder.feed.lt;
import com.tencent.mm.plugin.finder.viewmodel.component.l1;
import com.tencent.mm.plugin.finder.viewmodel.component.l70;
import java.util.Set;
import kotlin.Metadata;
import ph5.z;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/fragment/FinderLbsTabFragment;", "Lcom/tencent/mm/plugin/finder/ui/fragment/FinderHomeTabFragment;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderLbsTabFragment extends FinderHomeTabFragment {
    public FinderLbsTabFragment() {
        super(R.string.f6g, 2);
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public Set O() {
        return z.y0(new Class[]{l70.class, l1.class});
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment
    /* renamed from: W */
    public int getF114601s() {
        return 16;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment
    public void X() {
        l70 l70Var = (l70) N(l70.class);
        lt ltVar = l70Var.f126989d;
        if (ltVar != null) {
            ltVar.i(true);
        }
        js jsVar = l70Var.f126990e;
        if (jsVar != null) {
            jsVar.k(true);
        }
    }
}
