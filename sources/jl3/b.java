package jl3;

import com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.BaseFragment;
import com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.DemoEightFragment;

/* loaded from: classes9.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DemoEightFragment f280893d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(DemoEightFragment demoEightFragment) {
        super(0);
        this.f280893d = demoEightFragment;
    }

    @Override // di5.a
    public Object invoke() {
        DemoEightFragment demoEightFragment = this.f280893d;
        BaseFragment.O(demoEightFragment, 0, 1, null);
        demoEightFragment.P().k(true);
        demoEightFragment.P().getCommonConfig().f236601c = false;
        return oh5.f0.f319900a;
    }
}
