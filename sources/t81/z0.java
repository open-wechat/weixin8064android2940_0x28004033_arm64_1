package t81;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class z0 implements af.m0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g1 f362355a;

    public z0(g1 g1Var) {
        this.f362355a = g1Var;
    }

    @Override // af.m0
    public void a() {
        f1 f1Var = this.f362355a.f362299b;
        l61.m mVar = f1Var.f362289b;
        if (mVar != null) {
            ((com.tencent.mm.plugin.appbrand.pip.y) mVar).a(f1Var);
        }
    }

    @Override // af.m0
    public void d(boolean z16) {
        f1 f1Var = this.f362355a.f362299b;
        l61.m mVar = f1Var.f362289b;
        if (mVar != null) {
            ((com.tencent.mm.plugin.appbrand.pip.y) mVar).e(f1Var, z16);
        }
    }

    @Override // af.m0
    public void f() {
        f1 f1Var = this.f362355a.f362299b;
        l61.m mVar = f1Var.f362289b;
        if (mVar != null) {
            ((com.tencent.mm.plugin.appbrand.pip.y) mVar).f(f1Var);
        }
    }

    @Override // af.m0
    public void i() {
        g1 g1Var = this.f362355a;
        if (g1Var.f362299b.f362289b != null) {
            m2.j("MicroMsg.AppBrand.XWebVideoOriginVideoContainer", "onLoading from XWebOnPlayListener", null);
            f1 f1Var = g1Var.f362299b;
            ((com.tencent.mm.plugin.appbrand.pip.y) f1Var.f362289b).c(f1Var);
        }
    }

    @Override // af.m0
    public void l() {
        g1 g1Var = this.f362355a;
        if (g1Var.f362299b.f362289b != null) {
            m2.j("MicroMsg.AppBrand.XWebVideoOriginVideoContainer", "onLoadEnd from XWebOnPlayListener", null);
            f1 f1Var = g1Var.f362299b;
            ((com.tencent.mm.plugin.appbrand.pip.y) f1Var.f362289b).b(f1Var);
        }
    }

    @Override // af.m0
    public void onPause() {
        f1 f1Var = this.f362355a.f362299b;
        l61.m mVar = f1Var.f362289b;
        if (mVar != null) {
            ((com.tencent.mm.plugin.appbrand.pip.y) mVar).d(f1Var);
        }
    }

    @Override // af.m0
    public void onStop() {
        f1 f1Var = this.f362355a.f362299b;
        l61.m mVar = f1Var.f362289b;
        if (mVar != null) {
            ((com.tencent.mm.plugin.appbrand.pip.y) mVar).g(f1Var);
        }
    }
}
