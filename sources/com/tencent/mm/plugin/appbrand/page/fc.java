package com.tencent.mm.plugin.appbrand.page;

import android.util.Log;

/* loaded from: classes8.dex */
public abstract class fc implements db1.h {

    /* renamed from: a, reason: collision with root package name */
    public final p5 f81531a;

    /* renamed from: b, reason: collision with root package name */
    public final i8 f81532b;

    /* renamed from: c, reason: collision with root package name */
    public final String f81533c;

    public fc(p5 mPageView, i8 mPullDownWrapper) {
        kotlin.jvm.internal.o.g(mPageView, "mPageView");
        kotlin.jvm.internal.o.g(mPullDownWrapper, "mPullDownWrapper");
        this.f81531a = mPageView;
        this.f81532b = mPullDownWrapper;
        this.f81533c = "Luggage.MPPageViewPullDownExtensionImpl";
    }

    @Override // db1.h
    public void a(String style) {
        kotlin.jvm.internal.o.g(style, "style");
        p5 p5Var = this.f81531a;
        if (p5Var.isRunning()) {
            p5Var.p(new bc(this, this, style));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e(this.f81533c, "runOnUiThread PageView destroyed, stack=" + Log.getStackTraceString(new Throwable()), null);
    }

    @Override // db1.h
    public void c(boolean z16) {
        p5 p5Var = this.f81531a;
        if (p5Var.isRunning()) {
            p5Var.p(new yb(this, this, z16));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e(this.f81533c, "runOnUiThread PageView destroyed, stack=" + Log.getStackTraceString(new Throwable()), null);
    }

    @Override // db1.h
    public void d() {
        StringBuilder sb6 = new StringBuilder("AppBrandPullDown invoke entered startPullDownRefresh appId:");
        p5 p5Var = this.f81531a;
        sb6.append(p5Var.getAppId());
        sb6.append(" url:");
        sb6.append(p5Var.e1());
        String string = sb6.toString();
        String str = this.f81533c;
        com.tencent.mm.sdk.platformtools.m2.j(str, string, null);
        if (p5Var.isRunning()) {
            p5Var.p(new dc(this, this));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e(str, "runOnUiThread PageView destroyed, stack=" + Log.getStackTraceString(new Throwable()), null);
    }

    @Override // db1.h
    public void e() {
        p5 p5Var = this.f81531a;
        if (p5Var.isRunning()) {
            p5Var.p(new ec(this, this));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e(this.f81533c, "runOnUiThread PageView destroyed, stack=" + Log.getStackTraceString(new Throwable()), null);
    }

    @Override // db1.h
    public void f(boolean z16) {
        p5 p5Var = this.f81531a;
        if (p5Var.isRunning()) {
            p5Var.p(new xb(this, this, z16));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e(this.f81533c, "runOnUiThread PageView destroyed, stack=" + Log.getStackTraceString(new Throwable()), null);
    }

    @Override // db1.h
    public void g(db1.g style, int i16) {
        kotlin.jvm.internal.o.g(style, "style");
        p5 p5Var = this.f81531a;
        if (p5Var.isRunning()) {
            p5Var.p(new ac(this, this, style, i16));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e(this.f81533c, "runOnUiThread PageView destroyed, stack=" + Log.getStackTraceString(new Throwable()), null);
    }

    @Override // db1.h
    public void h(String text) {
        kotlin.jvm.internal.o.g(text, "text");
        p5 p5Var = this.f81531a;
        if (p5Var.isRunning()) {
            p5Var.p(new cc(this, this, text));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e(this.f81533c, "runOnUiThread PageView destroyed, stack=" + Log.getStackTraceString(new Throwable()), null);
    }

    @Override // db1.h
    public void requestDisallowInterceptTouchEvent(boolean z16) {
        p5 p5Var = this.f81531a;
        if (p5Var.isRunning()) {
            p5Var.p(new zb(this, this, z16));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e(this.f81533c, "runOnUiThread PageView destroyed, stack=" + Log.getStackTraceString(new Throwable()), null);
    }
}
