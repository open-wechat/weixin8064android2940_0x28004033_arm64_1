package jl3;

import com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.DemoSevFragment;

/* loaded from: classes9.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DemoSevFragment f280917d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(DemoSevFragment demoSevFragment) {
        super(0);
        this.f280917d = demoSevFragment;
    }

    @Override // di5.a
    public Object invoke() {
        int iD = hi5.e.f262034d.d(10) + 3;
        DemoSevFragment demoSevFragment = this.f280917d;
        demoSevFragment.V();
        if (iD < 10) {
            demoSevFragment.P().h();
        } else {
            demoSevFragment.P().f(true);
        }
        return oh5.f0.f319900a;
    }
}
