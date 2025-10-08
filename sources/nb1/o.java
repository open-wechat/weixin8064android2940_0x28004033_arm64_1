package nb1;

import android.content.Context;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.ViewGroup;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.platform.window.WxaWindowLayoutParams;

/* loaded from: classes8.dex */
public final class o implements g {

    /* renamed from: d */
    public final g f309631d;

    /* renamed from: e */
    public final p f309632e;

    public o(g base, p windowViewImplScope) {
        kotlin.jvm.internal.o.g(base, "base");
        kotlin.jvm.internal.o.g(windowViewImplScope, "windowViewImplScope");
        this.f309631d = base;
        this.f309632e = windowViewImplScope;
    }

    @Override // nb1.g
    public void G1(WxaWindowLayoutParams params, AppBrandRuntime runtime) {
        kotlin.jvm.internal.o.g(params, "params");
        kotlin.jvm.internal.o.g(runtime, "runtime");
        this.f309631d.G1(params, runtime);
    }

    @Override // nb1.g
    public boolean H2() {
        return this.f309631d.H2();
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        g other = (g) obj;
        kotlin.jvm.internal.o.g(other, "other");
        if (!(other instanceof o)) {
            return -1;
        }
        o oVar = (o) other;
        if (kotlin.jvm.internal.o.b(oVar.f309632e, this.f309632e)) {
            return this.f309631d.compareTo(oVar.f309631d);
        }
        return -1;
    }

    @Override // nb1.g, nb1.p
    public k createFullscreenHandler(i iVar) {
        k kVarCreateFullscreenHandler = this.f309632e.createFullscreenHandler(iVar);
        if (kVarCreateFullscreenHandler != null) {
            return kVarCreateFullscreenHandler;
        }
        k kVarCreateFullscreenHandler2 = this.f309631d.createFullscreenHandler(iVar);
        kotlin.jvm.internal.o.f(kVarCreateFullscreenHandler2, "createFullscreenHandler(...)");
        return kVarCreateFullscreenHandler2;
    }

    @Override // nb1.p
    public boolean forceLightMode() {
        return this.f309632e.forceLightMode();
    }

    @Override // nb1.g
    public Context getContext() {
        Context context = this.f309631d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return context;
    }

    @Override // nb1.g
    public e getNavigationBar() {
        return this.f309631d.getNavigationBar();
    }

    @Override // nb1.g, nb1.p
    public n getOrientationHandler() {
        n orientationHandler = this.f309632e.getOrientationHandler();
        if (orientationHandler != null) {
            return orientationHandler;
        }
        n orientationHandler2 = this.f309631d.getOrientationHandler();
        kotlin.jvm.internal.o.f(orientationHandler2, "getOrientationHandler(...)");
        return orientationHandler2;
    }

    @Override // nb1.g
    public Rect getSafeAreaInsets() {
        return this.f309631d.getSafeAreaInsets();
    }

    @Override // nb1.p
    public float getScale() {
        return this.f309632e.getScale();
    }

    @Override // nb1.p
    public f getStatusBar() {
        return this.f309632e.getStatusBar();
    }

    @Override // nb1.g, nb1.p
    public DisplayMetrics getVDisplayMetrics() {
        DisplayMetrics vDisplayMetrics = this.f309632e.getVDisplayMetrics();
        kotlin.jvm.internal.o.f(vDisplayMetrics, "getVDisplayMetrics(...)");
        return vDisplayMetrics;
    }

    @Override // nb1.g
    public ViewGroup.LayoutParams i3(AppBrandRuntime appBrandRuntime) {
        ViewGroup.LayoutParams layoutParamsI3 = this.f309631d.i3(appBrandRuntime);
        kotlin.jvm.internal.o.f(layoutParamsI3, "getWindowLayoutParams(...)");
        return layoutParamsI3;
    }

    @Override // nb1.g
    public boolean isInMultiWindowMode() {
        return this.f309631d.isInMultiWindowMode();
    }

    @Override // nb1.p
    public boolean isLargeScreenWindow() {
        return this.f309632e.isLargeScreenWindow();
    }

    @Override // nb1.g
    public void q6(int i16, AppBrandRuntime runtime) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        this.f309631d.q6(i16, runtime);
    }

    @Override // nb1.g, nb1.p
    public void setSoftOrientation(String name) {
        kotlin.jvm.internal.o.g(name, "name");
        this.f309632e.setSoftOrientation(name);
    }

    @Override // nb1.g
    public void setWindowDescription(d description) {
        kotlin.jvm.internal.o.g(description, "description");
        this.f309631d.setWindowDescription(description);
    }

    @Override // nb1.g, nb1.p
    public boolean shouldInLargeScreenCompatMode() {
        return this.f309632e.shouldInLargeScreenCompatMode();
    }
}
