package com.tencent.mm.plugin.finder.live.fragment;

import com.tencent.mm.plugin.finder.live.component.FinderLiveAnchorUIC;
import com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment;
import java.util.Set;
import kotlin.Metadata;
import p62.v1;
import ph5.o1;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/fragment/FinderLiveAnchorFragment;", "Lcom/tencent/mm/plugin/finder/ui/fragment/MMFinderFragment;", "<init>", "()V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveAnchorFragment extends MMFinderFragment {

    /* renamed from: n */
    public boolean f105766n;

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    /* renamed from: O */
    public Set getF116373n() {
        return this.f105766n ? o1.a(v1.class) : o1.a(FinderLiveAnchorUIC.class);
    }
}
