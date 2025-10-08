package com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import jl3.g0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/repairer/ui/demo/refresh/fragment/DemoTwoFragment;", "Lcom/tencent/mm/plugin/repairer/ui/demo/refresh/fragment/BaseFragment;", "<init>", "()V", "ui-repairer_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class DemoTwoFragment extends BaseFragment {
    @Override // com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.BaseFragment
    public void S() {
    }

    @Override // com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.BaseFragment
    public void T(View view) {
        o.g(view, "view");
        View viewFindViewById = view.findViewById(R.id.lr1);
        o.f(viewFindViewById, "findViewById(...)");
        this.f148746e = (WxRefreshLayout) viewFindViewById;
        P().setOnSimpleAction(new g0(this));
    }

    @Override // com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.BaseFragment
    public int getLayoutId() {
        return R.layout.cfg;
    }
}
