package com.tencent.mm.plugin.appbrand.jsapi.biz;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class e0 implements r11.f {

    /* renamed from: d */
    public final /* synthetic */ f0 f75476d;

    public e0(f0 f0Var) {
        this.f75476d = f0Var;
    }

    @Override // r11.f
    public void a(String str, r11.b bVar) {
        r11.h hVar;
        m2.j("MicroMsg.JsApiHandleBrandPersonalCenterAction", "onRunningStateChanged appId:" + str + " state:" + bVar, null);
        if ((bVar == null ? -1 : d0.f75475a[bVar.ordinal()]) != 1) {
            return;
        }
        AppBrandRuntime appBrandRuntime = this.f75476d.f75477g;
        if (appBrandRuntime != null && (hVar = appBrandRuntime.M) != null) {
            hVar.c(this);
        }
        AppBrandRuntime appBrandRuntime2 = this.f75476d.f75477g;
        if (appBrandRuntime2 != null) {
            appBrandRuntime2.n();
        }
    }
}
