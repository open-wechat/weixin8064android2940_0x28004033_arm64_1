package eb1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.page.u2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import kotlin.jvm.internal.o;
import wd1.c0;
import wd1.g2;

/* loaded from: classes6.dex */
public abstract class e implements j {
    @Override // eb1.j
    public n a() {
        return n.f220067e;
    }

    @Override // eb1.j
    public boolean b(AppBrandRuntime runtime, String scene, Runnable runnable) {
        boolean z16;
        o.g(runtime, "runtime");
        o.g(scene, "scene");
        u2 currentPage = runtime.d0().getCurrentPage();
        l lVarX = currentPage != null ? currentPage.x(n.f220067e) : null;
        if (lVarX == null) {
            m2.j("MicroMsg.BaseAppBrandPageNavigateBackInterceptor", "navigateBackInterceptionInfo is null", null);
            return false;
        }
        if (!lVarX.a(scene)) {
            m2.j("MicroMsg.BaseAppBrandPageNavigateBackInterceptor", "scene:[" + scene + "] disable", null);
            return false;
        }
        if (runtime.d0().getPageCount() <= 1) {
            m2.j("MicroMsg.BaseAppBrandPageNavigateBackInterceptor", "leave current wxa, can't intercept", null);
            return false;
        }
        ge.n nVar = (ge.n) runtime;
        if (nVar.a0().f28816z == 7) {
            m2.j("MicroMsg.AppBrandPageNavigateBackInterceptorWC", "fake native wxa, can't intercept", null);
            z16 = false;
        } else {
            z16 = true;
        }
        if (!z16) {
            m2.j("MicroMsg.BaseAppBrandPageNavigateBackInterceptor", "custom intercept return false", null);
            return false;
        }
        m2.j("MicroMsg.BaseAppBrandPageNavigateBackInterceptor", "show navigate back interception dialog", null);
        wd1.b bVar = new wd1.b(runtime.U());
        String str = lVarX.f220062a;
        if (x8.K0(str)) {
            str = "";
        }
        bVar.s(str);
        bVar.setCanceledOnTouchOutside(false);
        bVar.setCancelable(false);
        bVar.w(R.string.a32, new c(this, runnable, runtime, bVar));
        bVar.t(R.string.a33, new d(this, runtime, bVar));
        g2 g2VarW = runtime.W();
        if (g2VarW != null) {
            ((c0) g2VarW).b(bVar);
        }
        ((a) this).c(nVar, 1);
        return true;
    }

    @Override // eb1.j
    public i priority() {
        return h.f220060b;
    }
}
