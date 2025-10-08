package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import wq4.qj;

/* loaded from: classes8.dex */
public class nc implements com.tencent.mm.plugin.appbrand.jsapi.fakenative.i0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.a5 f79954a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f79955b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f79956c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f79957d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ oc f79958e;

    public nc(oc ocVar, com.tencent.mm.plugin.appbrand.service.a5 a5Var, String str, String str2, int i16) {
        this.f79958e = ocVar;
        this.f79954a = a5Var;
        this.f79955b = str;
        this.f79956c = str2;
        this.f79957d = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.fakenative.i0
    public void a(String str, String str2, boolean z16, boolean z17, qj qjVar) {
        oc ocVar = this.f79958e;
        ocVar.ga();
        if (z17 || ocVar.f79992d) {
            return;
        }
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(str);
        com.tencent.mm.plugin.appbrand.service.a5 a5Var = this.f79954a;
        String str3 = this.f79956c;
        String str4 = this.f79955b;
        if (zK0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WeAppLauncher", "openBusinessViewByOpenSdk, invalid businessType", null);
            a5Var.e();
            com.tencent.mm.plugin.appbrand.jsapi.fakenative.z.b(null, str4, null, str3, -3);
            return;
        }
        AppBrandStatObject appBrandStatObject = new AppBrandStatObject();
        appBrandStatObject.f82713f = 1069;
        appBrandStatObject.f82714g = str4;
        AppBrandLaunchReferrer appBrandLaunchReferrer = new AppBrandLaunchReferrer();
        appBrandLaunchReferrer.f72895e = str4;
        appBrandLaunchReferrer.f72894d = 4;
        appBrandLaunchReferrer.f72902o = str3;
        appBrandLaunchReferrer.f72901n = 5;
        if (AppBrandLaunchProxyUI.V6(com.tencent.mm.sdk.platformtools.a3.f181960a, null, str, str2, this.f79957d, -1, appBrandStatObject, appBrandLaunchReferrer, null)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeAppLauncher", "openBusinessViewByOpenSdk, launch success", null);
            a5Var.d();
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WeAppLauncher", "openBusinessViewByOpenSdk, launch fail", null);
            a5Var.e();
            com.tencent.mm.plugin.appbrand.jsapi.fakenative.z.b(null, str4, null, str3, -3);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.fakenative.i0
    public void b(int i16, String str, boolean z16, qj qjVar) {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WeAppLauncher", "openBusinessViewByOpenSdk, launch fail, CGI errCode:%d, errMsg:%s", Integer.valueOf(i16), str);
        if (z16) {
            return;
        }
        this.f79958e.ga();
        this.f79954a.e();
        com.tencent.mm.plugin.appbrand.jsapi.fakenative.z.b(null, this.f79955b, null, this.f79956c, -3);
    }
}
