package jl3;

import com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.DemoSevFragment;

/* loaded from: classes9.dex */
public final class x implements k75.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DemoSevFragment f280919a;

    public x(DemoSevFragment demoSevFragment) {
        this.f280919a = demoSevFragment;
    }

    @Override // k75.c
    public void a(boolean z16) {
        ah0.v.T(1000L, new w(this.f280919a));
    }

    @Override // k75.c
    public boolean onLoadMore() {
        ah0.v.T(1000L, new v(this.f280919a));
        return true;
    }
}
