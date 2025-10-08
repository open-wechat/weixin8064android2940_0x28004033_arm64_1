package hd;

import com.tencent.luggage.sdk.jsapi.component.service.x;
import com.tencent.mm.plugin.appbrand.keylogger.w;
import com.tencent.mm.plugin.appbrand.page.o2;
import com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class n implements ng.t {

    /* renamed from: a, reason: collision with root package name */
    public boolean f260594a = true;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f260595b;

    public n(a aVar, b bVar) {
        this.f260595b = aVar;
    }

    @Override // ng.t
    public void a(Object obj, boolean z16) {
    }

    @Override // ng.t
    public void b(Object obj, int i16, int i17, boolean z16, boolean z17) {
        if (!this.f260594a) {
            d();
        } else {
            this.f260594a = false;
            w.e(this.f260595b.M(), KSProcessWeAppLaunch.stepSurfaceAvailable);
        }
    }

    @Override // ng.t
    public void c(Object obj, int i16, int i17) {
        d();
    }

    public final void d() {
        x xVar = (x) this.f260595b.F();
        if (xVar != null) {
            m2.j("Luggage.AppBrandGameServiceLogicImp", "hy: on resizeWindow", null);
            o2 o2Var = new o2();
            xVar.getClass();
            o2Var.p(xVar);
            o2Var.m();
        }
    }
}
