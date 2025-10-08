package com.tencent.mm.plugin.appbrand.widget;

import android.app.Activity;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final k6 f85883a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f85884b;

    /* renamed from: c, reason: collision with root package name */
    public ViewTreeObserver f85885c;

    /* renamed from: d, reason: collision with root package name */
    public final di5.a f85886d;

    public h(k6 runtime) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        this.f85883a = runtime;
        this.f85886d = new d(this);
    }

    public final void a() {
        com.tencent.mm.plugin.appbrand.page.z zVar = this.f85883a.f70485u1;
        if (zVar == null) {
            return;
        }
        View viewO = zVar.o(1);
        View viewO2 = this.f85883a.f70485u1.o(2);
        if (!vt0.h.f385975a.b(null, this.f85883a.f70470m)) {
            if (viewO == null || viewO2 == null || viewO2.getTop() == viewO.getMeasuredHeight()) {
                return;
            }
            viewO2.setY(viewO.getMeasuredHeight());
            m2.j("MicroMsg.AppBrandExternalCoverWidgetManager", "set widgetContainer setY[" + viewO2.getTop() + ']', null);
            return;
        }
        if (viewO2 != null) {
            cb1.v vVar = this.f85883a.f70493y;
            vVar.getClass();
            Rect rect = new Rect();
            cb1.i iVar = vVar.f21685c;
            if (iVar == null) {
                kotlin.jvm.internal.o.o("capsuleBarView");
                throw null;
            }
            iVar.getHitRect(rect);
            viewO2.setTop(rect.top);
        }
    }

    public final void b(AppBrandInitConfigWC appBrandInitConfigWC) {
        Activity activityU = this.f85883a.U();
        if (activityU == null) {
            return;
        }
        try {
            if (TextUtils.isEmpty(appBrandInitConfigWC.f72880s2)) {
                this.f85883a.f70485u1.C();
                c();
                return;
            }
            d0 d0Var = (d0) Class.forName(appBrandInitConfigWC.f72880s2).newInstance();
            String coverWidgetBuildData = appBrandInitConfigWC.f72881t2;
            kotlin.jvm.internal.o.f(coverWidgetBuildData, "coverWidgetBuildData");
            View viewD = d0Var.d(activityU, coverWidgetBuildData);
            if (vt0.h.f385975a.b(null, this.f85883a.f70470m)) {
                ((k31.d) d0Var).e(this.f85883a);
            }
            viewD.setLayoutParams(d0Var.c());
            this.f85883a.f70485u1.C();
            this.f85883a.f70485u1.z(viewD, d0Var.a());
            a();
            e();
        } catch (ClassNotFoundException e16) {
            m2.n("MicroMsg.AppBrandExternalCoverWidgetManager", e16, "", "");
        } catch (IllegalAccessException e17) {
            m2.n("MicroMsg.AppBrandExternalCoverWidgetManager", e17, "", "");
        } catch (InstantiationException e18) {
            m2.n("MicroMsg.AppBrandExternalCoverWidgetManager", e18, "", "");
        }
    }

    public final void c() {
        if (this.f85884b) {
            View viewO = this.f85883a.f70485u1.o(1);
            d();
            viewO.getViewTreeObserver().removeOnGlobalLayoutListener(new f(this.f85886d));
            this.f85884b = false;
        }
    }

    public final void d() {
        ViewTreeObserver viewTreeObserver = this.f85885c;
        boolean z16 = false;
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            z16 = true;
        }
        if (z16) {
            ViewTreeObserver viewTreeObserver2 = this.f85885c;
            kotlin.jvm.internal.o.d(viewTreeObserver2);
            viewTreeObserver2.removeOnGlobalLayoutListener(new f(this.f85886d));
        }
        this.f85885c = null;
    }

    public final void e() {
        if (this.f85884b) {
            return;
        }
        View viewO = this.f85883a.f70485u1.o(1);
        d();
        ViewTreeObserver viewTreeObserver = viewO.getViewTreeObserver();
        this.f85885c = viewTreeObserver;
        viewTreeObserver.addOnGlobalLayoutListener(new f(this.f85886d));
        viewO.addOnAttachStateChangeListener(new g(viewO, this));
        this.f85884b = true;
    }
}
