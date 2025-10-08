package jl3;

import com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.BaseFragment;
import com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.DemoFourFragment;

/* loaded from: classes9.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DemoFourFragment f280906d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(DemoFourFragment demoFourFragment) {
        super(0);
        this.f280906d = demoFourFragment;
    }

    @Override // di5.a
    public Object invoke() {
        DemoFourFragment demoFourFragment = this.f280906d;
        BaseFragment.O(demoFourFragment, 0, 1, null);
        demoFourFragment.P().k(true);
        demoFourFragment.P().getCommonConfig().f236602d = true;
        return oh5.f0.f319900a;
    }
}
