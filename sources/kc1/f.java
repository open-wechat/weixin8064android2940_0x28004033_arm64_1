package kc1;

import android.app.Activity;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import wd1.c0;

/* loaded from: classes6.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final f f288338a = new f();

    /* renamed from: b, reason: collision with root package name */
    public static b f288339b;

    public final void a(AppBrandRuntime runtime) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        p5 pageView = runtime.d0().getPageView();
        if (pageView == null) {
            m2.s("Luggage.AppBrandTranslateLogic", "translateClick error, pageView is null, runtime:" + runtime, null);
            return;
        }
        m mVar = pageView.f81874p1;
        m2.j("Luggage.AppBrandTranslateLogic", "translateClick pageState:" + mVar, null);
        if (mVar != m.f288349f) {
            if (mVar == m.f288350g) {
                o oVar = new o();
                t8 t8VarG0 = runtime.g0();
                kotlin.jvm.internal.o.f(t8VarG0, "getService(...)");
                oVar.x(t8VarG0, 0);
                return;
            }
            return;
        }
        Activity activityU = runtime.U();
        if (activityU == null) {
            m2.s("Luggage.AppBrandTranslateLogic", "translateClick error, context is null, runtime:" + runtime, null);
        } else {
            wd1.b bVar = new wd1.b(activityU);
            bVar.B(R.string.m6v);
            bVar.x(activityU.getString(R.string.m4l), true, new e(activityU));
            bVar.u(activityU.getString(R.string.m6x), true, null);
            ((c0) runtime.W()).b(bVar);
        }
    }
}
