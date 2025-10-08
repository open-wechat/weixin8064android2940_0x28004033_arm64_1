package jl3;

import com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.DemoNineFragment;
import com.tencent.mm.view.refreshLayout.horizontal.WxHRefreshLayout;

/* loaded from: classes9.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DemoNineFragment f280911d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(DemoNineFragment demoNineFragment) {
        super(0);
        this.f280911d = demoNineFragment;
    }

    @Override // di5.a
    public Object invoke() {
        DemoNineFragment demoNineFragment = this.f280911d;
        demoNineFragment.V();
        WxHRefreshLayout wxHRefreshLayout = demoNineFragment.f148759i;
        if (wxHRefreshLayout != null) {
            wxHRefreshLayout.f(true);
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("hRefreshLayout");
        throw null;
    }
}
