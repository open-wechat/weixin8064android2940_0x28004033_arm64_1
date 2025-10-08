package jl3;

import com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.BaseFragment;
import com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.DemoOneFragment;

/* loaded from: classes9.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DemoOneFragment f280915d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(DemoOneFragment demoOneFragment) {
        super(0);
        this.f280915d = demoOneFragment;
    }

    @Override // di5.a
    public Object invoke() {
        DemoOneFragment demoOneFragment = this.f280915d;
        BaseFragment.O(demoOneFragment, 0, 1, null);
        demoOneFragment.P().k(true);
        return oh5.f0.f319900a;
    }
}
