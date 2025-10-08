package jl3;

import com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.BaseFragment;
import com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.DemoNineFragment;
import com.tencent.mm.view.refreshLayout.horizontal.WxHRefreshLayout;

/* loaded from: classes9.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DemoNineFragment f280912d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(DemoNineFragment demoNineFragment) {
        super(0);
        this.f280912d = demoNineFragment;
    }

    @Override // di5.a
    public Object invoke() {
        DemoNineFragment demoNineFragment = this.f280912d;
        BaseFragment.O(demoNineFragment, 0, 1, null);
        WxHRefreshLayout wxHRefreshLayout = demoNineFragment.f148759i;
        if (wxHRefreshLayout == null) {
            kotlin.jvm.internal.o.o("hRefreshLayout");
            throw null;
        }
        wxHRefreshLayout.k(true);
        WxHRefreshLayout wxHRefreshLayout2 = demoNineFragment.f148759i;
        if (wxHRefreshLayout2 == null) {
            kotlin.jvm.internal.o.o("hRefreshLayout");
            throw null;
        }
        wxHRefreshLayout2.getCommonConfig().f236602d = false;
        wxHRefreshLayout2.getCommonConfig().f236601c = false;
        return oh5.f0.f319900a;
    }
}
