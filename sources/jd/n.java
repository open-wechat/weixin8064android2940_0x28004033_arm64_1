package jd;

import android.content.res.Configuration;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class n implements db1.e, nb1.l, db1.c {

    /* renamed from: a, reason: collision with root package name */
    public final p5 f279261a;

    /* renamed from: b, reason: collision with root package name */
    public String f279262b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f279263c = false;

    /* renamed from: d, reason: collision with root package name */
    public boolean f279264d = false;

    public n(p5 p5Var, String str) {
        this.f279261a = p5Var;
        this.f279262b = str;
    }

    @Override // nb1.l
    public void a(nb1.m mVar, boolean z16) {
        Object[] objArr = new Object[2];
        objArr[0] = mVar == null ? "null" : mVar.name();
        objArr[1] = Boolean.valueOf(z16);
        m2.j("Luggage.WAGamePageViewOrientationExtensionImpl[AppBrandSplashAd]", "onOrientationChanged requested[%s], success[%b]", objArr);
    }

    @Override // db1.c
    public void b() {
        this.f279263c = true;
        p5 p5Var = this.f279261a;
        if (p5Var.Q0() == null || !p5Var.Q0().c()) {
            e(null);
        } else {
            p5Var.Q0().d(new m(this));
        }
        e(null);
    }

    @Override // db1.c
    public void c() {
        this.f279263c = false;
    }

    @Override // db1.e
    public boolean d() {
        return false;
    }

    @Override // db1.e
    public void e(nb1.l lVar) {
        boolean z16 = this.f279264d;
        p5 p5Var = this.f279261a;
        if (z16) {
            m2.s("Luggage.WAGamePageViewOrientationExtensionImpl[AppBrandSplashAd]", "resetPageOrientation but destroyed, appId:%s", p5Var.getAppId());
            return;
        }
        nb1.g gVar = p5Var.Y;
        if (gVar == null || gVar.getOrientationHandler() == null) {
            if (lVar != null) {
                lVar.a(null, false);
            }
        } else {
            if (p5Var.getRuntime().y0()) {
                m2.o("Luggage.WAGamePageViewOrientationExtensionImpl[AppBrandSplashAd]", "resetPageOrientation, game is showing launch ad, ignore changing orientation", new Object[0]);
                if (lVar != null) {
                    lVar.a(null, false);
                    return;
                }
                return;
            }
            nb1.m mVarC = nb1.m.c(this.f279262b);
            m2.o("Luggage.WAGamePageViewOrientationExtensionImpl[AppBrandSplashAd]", "resetPageOrientation, appId[%s], orientation[%s]", p5Var.getAppId(), mVarC);
            if (mVarC != null) {
                p5Var.Y.getOrientationHandler().b(mVarC, new l(this, lVar));
            }
        }
    }

    @Override // db1.e
    public void f(String str) {
        m2.j("Luggage.WAGamePageViewOrientationExtensionImpl[AppBrandSplashAd]", "setRequestedOrientation[%s] appId[%s]", str, this.f279261a.getAppId());
        if (str == null || str.isEmpty()) {
            return;
        }
        this.f279262b = str;
    }

    @Override // db1.e
    public String getRequestedOrientation() {
        return this.f279262b;
    }

    @Override // db1.c
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // db1.c
    public void onDestroy() {
        this.f279263c = false;
        this.f279264d = true;
    }
}
