package jl3;

import com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.DemoEightFragment;

/* loaded from: classes9.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DemoEightFragment f280891d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(DemoEightFragment demoEightFragment) {
        super(0);
        this.f280891d = demoEightFragment;
    }

    @Override // di5.a
    public Object invoke() {
        DemoEightFragment demoEightFragment = this.f280891d;
        demoEightFragment.V();
        demoEightFragment.P().f(true);
        demoEightFragment.P().getCommonConfig().f236602d = false;
        return oh5.f0.f319900a;
    }
}
