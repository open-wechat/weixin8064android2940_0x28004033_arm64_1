package jl3;

import com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.DemoFiveFragment;

/* loaded from: classes9.dex */
public final class i implements k75.c {

    /* renamed from: a */
    public final /* synthetic */ DemoFiveFragment f280904a;

    public i(DemoFiveFragment demoFiveFragment) {
        this.f280904a = demoFiveFragment;
    }

    @Override // k75.c
    public void a(boolean z16) {
        ah0.v.T(1000L, new h(this.f280904a));
    }

    @Override // k75.c
    public boolean onLoadMore() {
        ah0.v.T(1000L, new g(this.f280904a));
        return true;
    }
}
