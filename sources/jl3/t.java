package jl3;

import com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.DemoOneFragment;

/* loaded from: classes9.dex */
public final class t implements k75.c {

    /* renamed from: a */
    public final /* synthetic */ DemoOneFragment f280916a;

    public t(DemoOneFragment demoOneFragment) {
        this.f280916a = demoOneFragment;
    }

    @Override // k75.c
    public void a(boolean z16) {
        ah0.v.T(1000L, new s(this.f280916a));
    }

    @Override // k75.c
    public boolean onLoadMore() {
        ah0.v.T(1000L, new r(this.f280916a));
        return true;
    }
}
