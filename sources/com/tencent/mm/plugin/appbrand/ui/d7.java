package com.tencent.mm.plugin.appbrand.ui;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.widget.AppBrandGlobalNativeWidgetContainerView;

/* loaded from: classes6.dex */
public class d7 extends com.tencent.mm.plugin.appbrand.kc {

    /* renamed from: a, reason: collision with root package name */
    public final AppBrandRuntime f84432a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f84433b;

    /* renamed from: c, reason: collision with root package name */
    public int f84434c = 0;

    public d7(Context context, AppBrandRuntime appBrandRuntime) {
        this.f84432a = appBrandRuntime;
        this.f84433b = context;
    }

    @Override // com.tencent.mm.plugin.appbrand.kc, com.tencent.mm.plugin.appbrand.jc
    public void a(MotionEvent motionEvent) {
        s83.a aVar;
        AppBrandRuntime appBrandRuntime = this.f84432a;
        if (g(appBrandRuntime) && (appBrandRuntime instanceof com.tencent.mm.plugin.appbrand.k6) && (aVar = ((fa1.e) ((com.tencent.mm.plugin.appbrand.k6) appBrandRuntime).o2().f13431d).f227598r.f227596a.f353839h) != null) {
            aVar.a(motionEvent);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.kc, com.tencent.mm.plugin.appbrand.jc
    public int b(boolean z16) {
        s83.a aVar;
        AppBrandRuntime appBrandRuntime = this.f84432a;
        if (g(appBrandRuntime) && (appBrandRuntime instanceof com.tencent.mm.plugin.appbrand.k6) && (aVar = ((fa1.e) ((com.tencent.mm.plugin.appbrand.k6) appBrandRuntime).o2().f13431d).f227598r.f227596a.f353839h) != null) {
            return aVar.h(z16);
        }
        return 1;
    }

    @Override // com.tencent.mm.plugin.appbrand.kc, com.tencent.mm.plugin.appbrand.jc
    public void c(View view, int i16, int i17) {
        com.tencent.mm.plugin.appbrand.page.u2 currentPage;
        AppBrandGlobalNativeWidgetContainerView appBrandGlobalNativeWidgetContainerView;
        AppBrandRuntime appBrandRuntime = this.f84432a;
        com.tencent.mm.plugin.appbrand.page.g3 g3VarD0 = appBrandRuntime.d0();
        if (g3VarD0 == null || (currentPage = g3VarD0.getCurrentPage()) == null || g3VarD0.t(currentPage) != null) {
            currentPage = null;
        }
        if (currentPage == null || (appBrandGlobalNativeWidgetContainerView = appBrandRuntime.f70483t1) == null) {
            return;
        }
        appBrandGlobalNativeWidgetContainerView.setTranslationX(i16);
        appBrandGlobalNativeWidgetContainerView.setTranslationY(i17);
    }

    @Override // com.tencent.mm.plugin.appbrand.jc
    public void d(int i16, float f16) {
        v83.f fVar;
        com.tencent.mm.plugin.appbrand.page.g3 g3VarD0;
        com.tencent.mm.plugin.appbrand.page.u2 currentPage;
        AppBrandRuntime appBrandRuntime = this.f84432a;
        if (1 == i16 && this.f84434c != 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeSwipeBackListener", "convertActivityToTranslucent onScrollStateChange", null);
            Activity activityA = mt4.a.a(this.f84433b);
            if (activityA instanceof AppBrandUI) {
                tw4.f.c(activityA, null);
                if (((AppBrandUI) activityA).m7() && (g3VarD0 = appBrandRuntime.d0()) != null && (currentPage = g3VarD0.getCurrentPage()) != null && g3VarD0.t(currentPage) == null) {
                    long jUptimeMillis = SystemClock.uptimeMillis() + 200;
                    currentPage.f304404z = jUptimeMillis;
                    currentPage.h();
                    el5.d dVar = new el5.d(currentPage);
                    currentPage.B = dVar;
                    currentPage.A.postAtTime(dVar, jUptimeMillis);
                }
            }
        }
        if (g(appBrandRuntime) && (appBrandRuntime instanceof com.tencent.mm.plugin.appbrand.k6)) {
            com.tencent.mm.plugin.appbrand.k6 k6Var = (com.tencent.mm.plugin.appbrand.k6) appBrandRuntime;
            if (1 == i16 && 1 != this.f84434c && (fVar = k6Var.o2().f13435h) != null) {
                ((v83.e) fVar).c();
            }
            s83.a aVar = ((fa1.e) k6Var.o2().f13431d).f227598r.f227596a.f353839h;
            if (aVar != null) {
                aVar.f(f16);
            }
        }
        this.f84434c = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.kc, com.tencent.mm.plugin.appbrand.jc
    public void e(int i16) {
        s83.a aVar;
        AppBrandRuntime appBrandRuntime = this.f84432a;
        if (g(appBrandRuntime) && (appBrandRuntime instanceof com.tencent.mm.plugin.appbrand.k6) && (aVar = ((fa1.e) ((com.tencent.mm.plugin.appbrand.k6) appBrandRuntime).o2().f13431d).f227598r.f227596a.f353839h) != null) {
            aVar.c(1, 0);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.kc, com.tencent.mm.plugin.appbrand.jc
    public boolean f() {
        AppBrandRuntime appBrandRuntime = this.f84432a;
        appBrandRuntime.d0().y(appBrandRuntime.d0().getCurrentPage(), "scene_swipe_back");
        return true;
    }

    public final boolean g(AppBrandRuntime appBrandRuntime) {
        if (!(appBrandRuntime instanceof com.tencent.mm.plugin.appbrand.k6)) {
            return false;
        }
        com.tencent.mm.plugin.appbrand.k6 k6Var = (com.tencent.mm.plugin.appbrand.k6) appBrandRuntime;
        return (k6Var.o2() == null || k6Var.o2().a()) ? false : true;
    }
}
