package com.tencent.mm.plugin.appbrand.launching;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import wq4.qj;

/* loaded from: classes8.dex */
public class kc implements com.tencent.mm.plugin.appbrand.jsapi.fakenative.i0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f79860a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f79861b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f79862c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f79863d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f79864e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f79865f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ oc f79866g;

    public kc(oc ocVar, String str, String str2, String str3, int i16, Context context, int i17) {
        this.f79866g = ocVar;
        this.f79860a = str;
        this.f79861b = str2;
        this.f79862c = str3;
        this.f79863d = i16;
        this.f79864e = context;
        this.f79865f = i17;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.fakenative.i0
    public void a(String str, String str2, boolean z16, boolean z17, qj qjVar) {
        oc ocVar = this.f79866g;
        ocVar.ga();
        if (z17 || ocVar.f79992d) {
            return;
        }
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(str);
        String str3 = this.f79860a;
        if (zK0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WeAppLauncher", "openBusinessViewByWebView, invalid businessType", null);
            com.tencent.mm.plugin.appbrand.jsapi.fakenative.z.e(str3, null, -4);
            return;
        }
        AppBrandStatObject appBrandStatObject = new AppBrandStatObject();
        appBrandStatObject.f82713f = 1055;
        StringBuilder sb6 = new StringBuilder();
        String str4 = this.f79861b;
        sb6.append(eo.r0.a(str4 == null ? "" : str4));
        sb6.append(":");
        String str5 = this.f79862c;
        sb6.append(str5);
        sb6.append(":");
        sb6.append(this.f79863d);
        appBrandStatObject.f82714g = sb6.toString();
        AppBrandLaunchReferrer appBrandLaunchReferrer = new AppBrandLaunchReferrer();
        appBrandLaunchReferrer.f72895e = str5;
        appBrandLaunchReferrer.f72894d = 2;
        appBrandLaunchReferrer.f72899i = str4;
        appBrandLaunchReferrer.f72902o = str3;
        appBrandLaunchReferrer.f72901n = 5;
        if (AppBrandLaunchProxyUI.V6(this.f79864e, null, str, str2, this.f79865f, -1, appBrandStatObject, appBrandLaunchReferrer, null)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeAppLauncher", "openBusinessViewByWebView, launch success", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WeAppLauncher", "openBusinessViewByWebView, launch fail", null);
            com.tencent.mm.plugin.appbrand.jsapi.fakenative.z.e(str3, null, -1);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.fakenative.i0
    public void b(int i16, String str, boolean z16, qj qjVar) {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WeAppLauncher", "openBusinessViewByWebView, launch fail, CGI errCode:%d, errMsg:%s", Integer.valueOf(i16), str);
        if (z16) {
            return;
        }
        this.f79866g.ga();
        com.tencent.mm.plugin.appbrand.jsapi.fakenative.z.e(this.f79860a, null, -2);
    }
}
