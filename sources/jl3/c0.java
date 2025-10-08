package jl3;

import com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.DemoSixFragment;

/* loaded from: classes9.dex */
public final class c0 implements k75.c {

    /* renamed from: a */
    public final /* synthetic */ DemoSixFragment f280896a;

    public c0(DemoSixFragment demoSixFragment) {
        this.f280896a = demoSixFragment;
    }

    @Override // k75.c
    public void a(boolean z16) {
        ah0.v.T(1000L, new b0(this.f280896a));
    }

    @Override // k75.c
    public boolean onLoadMore() {
        ah0.v.T(1000L, new a0(this.f280896a));
        return true;
    }
}
