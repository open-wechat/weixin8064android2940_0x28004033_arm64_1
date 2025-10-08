package com.tencent.mm.plugin.finder.ui.fragment;

import android.content.Context;
import android.content.Intent;
import bv4.n0;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.finder.search.k4;
import com.tencent.mm.plugin.finder.viewmodel.component.zg;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.o1;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/fragment/FinderFollowListFragment;", "Lcom/tencent/mm/plugin/finder/ui/fragment/FinderHomeTabFragment;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderFollowListFragment extends FinderHomeTabFragment {
    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public Set O() {
        return o1.a(zg.class);
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment
    /* renamed from: W */
    public int getF114601s() {
        return 12;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment
    public void b0() {
        k4 k4Var = k4.f118307a;
        k4.f118309c = null;
        Intent intent = new Intent();
        intent.putExtra("request_type", 3);
        intent.putExtra("need_history", false);
        j0 j0Var = (j0) n0.c(j0.class);
        Context contextRequireContext = requireContext();
        o.f(contextRequireContext, "requireContext(...)");
        j0Var.cb(contextRequireContext, null, intent);
    }
}
