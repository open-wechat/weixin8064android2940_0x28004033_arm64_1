package af;

import android.app.Activity;
import com.tencent.mm.plugin.appbrand.jsapi.w0;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes8.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public final lf.a f2775a;

    /* renamed from: b, reason: collision with root package name */
    public final w0 f2776b;

    /* renamed from: c, reason: collision with root package name */
    public WeakReference f2777c = null;

    /* renamed from: d, reason: collision with root package name */
    public boolean f2778d = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f2779e = false;

    /* renamed from: f, reason: collision with root package name */
    public boolean f2780f = false;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.plugin.appbrand.platform.window.activity.f0 f2781g = null;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.plugin.appbrand.jsapi.w f2782h = null;

    public c(lf.a aVar, w0 w0Var) {
        this.f2775a = aVar;
        this.f2776b = w0Var;
    }

    public abstract void a(String str, ze.f fVar);

    public abstract boolean b();

    public void c(ze.f fVar) {
        p5 p5VarL0;
        if (this.f2777c != null) {
            return;
        }
        com.tencent.mm.plugin.appbrand.jsapi.l lVarL = fVar.l();
        if (lVarL instanceof p5) {
            p5VarL0 = (p5) lVarL;
        } else {
            m2.s("MicroMsg.AppBrand.AbsAutoRotationPluginHandlerCommons", "setPageView, component(" + lVarL + ") is not AppBrandPageView", null);
            if (!(lVarL instanceof t8)) {
                m2.s("MicroMsg.AppBrand.AbsAutoRotationPluginHandlerCommons", "setPageView, component(" + lVarL + ") is not AppBrandService", null);
                return;
            }
            p5VarL0 = ((t8) lVarL).l0();
        }
        if (!this.f2780f) {
            if (this.f2781g == null) {
                this.f2781g = new a(this);
                this.f2782h = new b(this);
            }
            Activity activityL0 = p5VarL0.L0();
            if (activityL0 == null) {
                m2.s("MicroMsg.AppBrand.AbsAutoRotationPluginHandlerCommons", "listenOrientationChanged, null == activity", null);
            } else {
                com.tencent.mm.plugin.appbrand.platform.window.activity.e0 e0VarB = com.tencent.mm.plugin.appbrand.platform.window.activity.e0.b(activityL0);
                com.tencent.mm.plugin.appbrand.platform.window.activity.f0 orientationObserver = this.f2781g;
                kotlin.jvm.internal.o.g(orientationObserver, "orientationObserver");
                e0VarB.a(true);
                ((CopyOnWriteArrayList) e0VarB.f82490f).add(orientationObserver);
                p5VarL0.f(this.f2782h);
                this.f2780f = true;
            }
        }
        this.f2777c = new WeakReference(p5VarL0);
    }
}
