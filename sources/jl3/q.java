package jl3;

import com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.DemoNineFragment;

/* loaded from: classes9.dex */
public final class q implements k75.c {

    /* renamed from: a */
    public final /* synthetic */ DemoNineFragment f280913a;

    public q(DemoNineFragment demoNineFragment) {
        this.f280913a = demoNineFragment;
    }

    @Override // k75.c
    public void a(boolean z16) {
        ah0.v.T(1000L, new p(this.f280913a));
    }

    @Override // k75.c
    public boolean onLoadMore() {
        ah0.v.T(1000L, new o(this.f280913a));
        return true;
    }
}
