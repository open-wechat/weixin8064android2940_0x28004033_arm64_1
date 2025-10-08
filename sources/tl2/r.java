package tl2;

import androidx.lifecycle.k0;
import com.tencent.mm.plugin.finder.feed.or;
import com.tencent.mm.plugin.finder.ui.fragment.FinderLbsSameCityTabFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.u70;

/* loaded from: classes2.dex */
public final class r implements k0 {

    /* renamed from: d */
    public final /* synthetic */ FinderLbsSameCityTabFragment f365467d;

    public r(FinderLbsSameCityTabFragment finderLbsSameCityTabFragment) {
        this.f365467d = finderLbsSameCityTabFragment;
    }

    @Override // androidx.lifecycle.k0
    public final void onChanged(Object obj) {
        if (obj != null) {
            FinderLbsSameCityTabFragment finderLbsSameCityTabFragment = this.f365467d;
            if (finderLbsSameCityTabFragment.getLifecycle().b().a(androidx.lifecycle.n.RESUMED)) {
                or orVar = ((u70) finderLbsSameCityTabFragment.N(u70.class)).f127987e;
                if (orVar != null) {
                    or.i(orVar, 150L, false, false, null, 12, null);
                } else {
                    kotlin.jvm.internal.o.o("viewCallback");
                    throw null;
                }
            }
        }
    }
}
