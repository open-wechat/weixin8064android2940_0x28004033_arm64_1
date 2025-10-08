package com.tencent.mm.plugin.finder.member.ui;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import ff2.b;
import java.util.Set;
import jf2.q;
import kotlin.Metadata;
import p55.d;
import ph5.z;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/member/ui/FinderMemberCardListUI;", "Lcom/tencent/mm/plugin/finder/ui/fragment/FinderHomeTabFragment;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
@d(0)
/* loaded from: classes2.dex */
public final class FinderMemberCardListUI extends FinderHomeTabFragment {
    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public Set O() {
        return z.y0(new Class[]{b.class, q.class});
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public int getLayoutId() {
        return R.layout.b2s;
    }
}
