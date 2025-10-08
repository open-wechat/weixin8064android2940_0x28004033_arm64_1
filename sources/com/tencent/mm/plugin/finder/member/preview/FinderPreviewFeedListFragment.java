package com.tencent.mm.plugin.finder.member.preview;

import android.os.Bundle;
import com.tencent.mm.plugin.finder.ui.fragment.FinderReportFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.gu;
import java.util.HashSet;
import java.util.Set;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/member/preview/FinderPreviewFeedListFragment;", "Lcom/tencent/mm/plugin/finder/ui/fragment/FinderReportFragment;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderPreviewFeedListFragment extends FinderReportFragment {
    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderReportFragment, com.tencent.mm.ui.component.UIComponentFragment
    public Set O() {
        HashSet hashSetO0 = ph5.n0.O0(super.O());
        hashSetO0.add(gu.class);
        hashSetO0.add(y0.class);
        return hashSetO0;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderReportFragment, com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment
    public int W() {
        Bundle arguments = getArguments();
        return (arguments != null ? arguments.getInt("key_finder_member_feed_type") : 0) == 1 ? 208 : 207;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderReportFragment
    public int X() {
        return W();
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderReportFragment
    public int Y() {
        return 3;
    }
}
