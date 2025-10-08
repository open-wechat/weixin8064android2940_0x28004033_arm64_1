package jl3;

import com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.BaseFragment;
import com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.DemoSixFragment;

/* loaded from: classes9.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DemoSixFragment f280894d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(DemoSixFragment demoSixFragment) {
        super(0);
        this.f280894d = demoSixFragment;
    }

    @Override // di5.a
    public Object invoke() {
        DemoSixFragment demoSixFragment = this.f280894d;
        BaseFragment.O(demoSixFragment, 0, 1, null);
        demoSixFragment.P().k(true);
        return oh5.f0.f319900a;
    }
}
