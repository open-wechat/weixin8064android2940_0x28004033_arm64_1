package jl3;

import com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.DemoFourFragment;

/* loaded from: classes9.dex */
public final class l implements k75.c {

    /* renamed from: a */
    public final /* synthetic */ DemoFourFragment f280907a;

    public l(DemoFourFragment demoFourFragment) {
        this.f280907a = demoFourFragment;
    }

    @Override // k75.c
    public void a(boolean z16) {
        ah0.v.T(1000L, new k(this.f280907a));
    }

    @Override // k75.c
    public boolean onLoadMore() {
        ah0.v.T(1000L, new j(this.f280907a));
        return true;
    }
}
