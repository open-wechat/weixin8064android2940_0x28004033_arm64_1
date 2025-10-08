package jl3;

import com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.DemoTwoFragment;

/* loaded from: classes9.dex */
public final class g0 implements k75.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DemoTwoFragment f280902a;

    public g0(DemoTwoFragment demoTwoFragment) {
        this.f280902a = demoTwoFragment;
    }

    @Override // k75.c
    public void a(boolean z16) {
        ah0.v.T(1000L, new f0(this.f280902a));
    }

    @Override // k75.c
    public boolean onLoadMore() {
        ah0.v.T(1000L, new e0(this.f280902a));
        return true;
    }
}
