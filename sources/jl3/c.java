package jl3;

import com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.DemoEightFragment;

/* loaded from: classes9.dex */
public final class c implements k75.c {

    /* renamed from: a */
    public final /* synthetic */ DemoEightFragment f280895a;

    public c(DemoEightFragment demoEightFragment) {
        this.f280895a = demoEightFragment;
    }

    @Override // k75.c
    public void a(boolean z16) {
        ah0.v.T(1000L, new b(this.f280895a));
    }

    @Override // k75.c
    public boolean onLoadMore() {
        ah0.v.T(1000L, new a(this.f280895a));
        return true;
    }
}
