package com.tencent.luggage.sdk.jsapi.component.service;

import com.tencent.mm.appbrand.commonjni.AppBrandCommonBindingJni;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import org.chromium.base.BaseSwitches;

/* loaded from: classes8.dex */
public class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntime f28892d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f28893e;

    public a0(z zVar, AppBrandRuntime appBrandRuntime) {
        this.f28893e = zVar;
        this.f28892d = appBrandRuntime;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        z zVar = this.f28893e;
        AppBrandCommonBindingJni appBrandCommonBindingJni = zVar.f29066f.f28912a;
        String strM = zVar.M();
        String str2 = this.f28892d.i0().f258277r.f71012md5;
        if (this.f28893e.F() == null || ((x) this.f28893e.F()).z() == null) {
            str = "";
        } else {
            str = BaseSwitches.V + ((x) this.f28893e.F()).z().i();
        }
        appBrandCommonBindingJni.notifyRuntimeReady(strM, str2, str);
    }
}
