package com.tencent.mm.plugin.appbrand.app;

import android.text.TextUtils;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes8.dex */
public class h8 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f70772a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f70773b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.p4 f70774c;

    public h8(b8 b8Var, String str, String str2, com.tencent.mm.plugin.appbrand.service.p4 p4Var) {
        this.f70772a = str;
        this.f70773b = str2;
        this.f70774c = p4Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        String str = this.f70773b;
        com.tencent.mm.plugin.appbrand.service.p4 p4Var = this.f70774c;
        String uuid = this.f70772a;
        kotlin.jvm.internal.o.g(uuid, "uuid");
        new com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.c(uuid, 1, null, 4, null).j();
        try {
            lf0.g gVar = new lf0.g(str);
            if (!b8.aa(uuid, gVar)) {
                lf0.g gVar2 = new lf0.g(gVar.optString("invokeData"));
                String strOptString = gVar2.optString("miniprogramAppID");
                if (TextUtils.isEmpty(strOptString)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.ServiceForWebView", "privateOpenWeappFunctionalPage, invalid miniprogramAppId", null);
                    new com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.c(uuid, 4, null, 4, null).j();
                    if (p4Var != null) {
                        ((com.tencent.mm.plugin.webview.ui.tools.jsapi.j3) p4Var).a(false, "{}", 4);
                    }
                } else {
                    String strOptString2 = gVar2.optString(ConstantsKinda.INTENT_LITEAPP_PATH, "__wx__/open-api-redirecting-page");
                    String strOptString3 = gVar2.optString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
                    String strOptString4 = gVar.optString("runtimeAppid");
                    int iOptInt = gVar.optInt("runtimeLaunchScene", 1111);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.ServiceForWebView", "transferJson\uff1a%s, runtimeLaunchScene:%d", str, Integer.valueOf(iOptInt));
                    AppBrandStatObject appBrandStatObject = new AppBrandStatObject();
                    appBrandStatObject.f82713f = iOptInt;
                    appBrandStatObject.f82714g = strOptString4 + ":" + strOptString3;
                    AppBrandLaunchReferrer appBrandLaunchReferrer = new AppBrandLaunchReferrer();
                    appBrandLaunchReferrer.f72894d = 7;
                    appBrandLaunchReferrer.f72895e = null;
                    appBrandLaunchReferrer.f72904q = gVar2.toString();
                    LaunchParcel launchParcel = new LaunchParcel();
                    launchParcel.f80016e = strOptString;
                    launchParcel.f80020i = strOptString2;
                    launchParcel.f80024o = appBrandStatObject;
                    launchParcel.f80025p = appBrandLaunchReferrer;
                    launchParcel.f80040y = new g8(this);
                    ((com.tencent.mm.plugin.appbrand.launching.a) com.tencent.mm.plugin.appbrand.launching.precondition.x.f80161a).a(com.tencent.mm.sdk.platformtools.a3.f181960a, launchParcel);
                }
            } else if (p4Var != null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.ServiceForWebView", "interceptedByDirectApi done, cancel", null);
                ((com.tencent.mm.plugin.webview.ui.tools.jsapi.j3) p4Var).a(false, "{}", 4);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.ServiceForWebView", "privateOpenWeappFunctionalPage, parse failed e = %s, uuid = %s, json = %s", e16, uuid, str);
            new com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.c(uuid, 4, null, 4, null).j();
            if (p4Var != null) {
                ((com.tencent.mm.plugin.webview.ui.tools.jsapi.j3) p4Var).a(false, "{}", 4);
            }
        }
        return null;
    }
}
