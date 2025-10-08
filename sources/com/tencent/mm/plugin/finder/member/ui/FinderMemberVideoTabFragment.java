package com.tencent.mm.plugin.finder.member.ui;

import com.tencent.mm.plugin.finder.member.area.uic.FinderMemberVideoTabContentUIC;
import java.util.HashSet;
import java.util.Set;
import kotlin.Metadata;
import ph5.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/member/ui/FinderMemberVideoTabFragment;", "Lcom/tencent/mm/plugin/finder/member/ui/FinderMemberAreaTabFragment;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderMemberVideoTabFragment extends FinderMemberAreaTabFragment {
    @Override // com.tencent.mm.plugin.finder.member.ui.FinderMemberAreaTabFragment, com.tencent.mm.ui.component.UIComponentFragment
    public Set O() {
        HashSet hashSetO0 = n0.O0(super.O());
        hashSetO0.add(FinderMemberVideoTabContentUIC.class);
        return hashSetO0;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment
    public int c0() {
        return 3;
    }
}
