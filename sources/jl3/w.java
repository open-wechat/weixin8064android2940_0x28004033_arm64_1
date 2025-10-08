package jl3;

import com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.DemoSevFragment;

/* loaded from: classes9.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DemoSevFragment f280918d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(DemoSevFragment demoSevFragment) {
        super(0);
        this.f280918d = demoSevFragment;
    }

    @Override // di5.a
    public Object invoke() {
        int iD = hi5.e.f262034d.d(10) + 3;
        DemoSevFragment demoSevFragment = this.f280918d;
        demoSevFragment.N(iD);
        if (iD < 9) {
            demoSevFragment.P().l();
        } else {
            demoSevFragment.P().k(true);
        }
        return oh5.f0.f319900a;
    }
}
