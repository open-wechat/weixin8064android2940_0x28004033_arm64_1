package jl3;

import com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.BaseFragment;
import com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.DemoFiveFragment;

/* loaded from: classes9.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DemoFiveFragment f280903d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(DemoFiveFragment demoFiveFragment) {
        super(0);
        this.f280903d = demoFiveFragment;
    }

    @Override // di5.a
    public Object invoke() {
        DemoFiveFragment demoFiveFragment = this.f280903d;
        BaseFragment.O(demoFiveFragment, 0, 1, null);
        demoFiveFragment.P().k(true);
        return oh5.f0.f319900a;
    }
}
