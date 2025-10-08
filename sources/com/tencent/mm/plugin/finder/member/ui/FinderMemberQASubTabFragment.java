package com.tencent.mm.plugin.finder.member.ui;

import com.tencent.mm.plugin.finder.member.question.t;
import java.util.HashSet;
import java.util.Set;
import kotlin.Metadata;
import ph5.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/member/ui/FinderMemberQASubTabFragment;", "Lcom/tencent/mm/plugin/finder/member/ui/FinderMemberAreaTabFragment;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderMemberQASubTabFragment extends FinderMemberAreaTabFragment {

    /* renamed from: z */
    public int f114479z;

    @Override // com.tencent.mm.plugin.finder.member.ui.FinderMemberAreaTabFragment, com.tencent.mm.ui.component.UIComponentFragment
    /* renamed from: O */
    public Set getF116373n() {
        HashSet hashSetO0 = n0.O0(super.getF116373n());
        hashSetO0.add(t.class);
        return hashSetO0;
    }
}
