package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyTransparentUIProcessTask;
import java.util.HashSet;
import java.util.List;
import wq4.hr3;

/* loaded from: classes15.dex */
public class k7 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f76558d;

    /* renamed from: e */
    public final /* synthetic */ int f76559e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.modelbase.o f76560f;

    /* renamed from: g */
    public final /* synthetic */ l7 f76561g;

    public k7(l7 l7Var, int i16, int i17, com.tencent.mm.modelbase.o oVar) {
        this.f76561g = l7Var;
        this.f76558d = i16;
        this.f76559e = i17;
        this.f76560f = oVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        String strN;
        boolean zA;
        int i16;
        int i17 = this.f76558d;
        l7 l7Var = this.f76561g;
        if (i17 != 0 || this.f76559e != 0) {
            l7Var.f76576a.a(l7Var.f76577b, l7Var.f76587l.o("fail:check fail"));
            return;
        }
        hr3 hr3Var = (hr3) this.f76560f.f66621b.f66604a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLaunchApplicationDirectly", "launchApplication check result(showType:%d, errCode:%d, jumpFlog:%d)", Integer.valueOf(hr3Var.f400985f), Integer.valueOf(hr3Var.f400984e), Integer.valueOf(hr3Var.f400986g));
        com.tencent.mm.sdk.platformtools.r4 r4VarG = com.tencent.mm.sdk.platformtools.r4.G();
        boolean z16 = r4VarG != null ? r4VarG.getBoolean("AppBrandLaunchApplicationMockLogic#forceCheckLaunchAppSuccess", false) : false;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandLaunchApplicationMockLogic", "forceCheckLaunchAppSuccess#get, value: " + z16, null);
        if (!z16 && (i16 = hr3Var.f400984e) != 0) {
            if (i16 != 2) {
                l7Var.f76576a.a(l7Var.f76577b, l7Var.f76587l.o("fail:check fail 1"));
                return;
            } else {
                l7Var.f76576a.a(l7Var.f76577b, l7Var.f76587l.o("fail:check fail forbidden scene 2"));
                return;
            }
        }
        b1 b1Var = b1.f75360a;
        boolean zA2 = b1Var.a(l7Var.f76578c);
        String str = l7Var.f76580e;
        String str2 = l7Var.f76579d;
        com.tencent.mm.plugin.appbrand.t8 t8Var = l7Var.f76576a;
        if (!zA2) {
            if (str2 == null) {
                zA = false;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.CheckIsThirdAppInstalledLogic", "checkByAppId, appId: ".concat(str2), null);
                IPCBoolean iPCBoolean = (IPCBoolean) df0.a.d(new IPCString(str2), a1.f74259a);
                if (iPCBoolean != null ? iPCBoolean.f64400d : false) {
                    zA = true;
                } else {
                    zA = b1Var.a(str2 + "://" + str);
                }
            }
            if (!zA) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLaunchApplicationDirectly", "launchApplication, no weishi app", null);
                if (hr3Var.f400986g == 1) {
                    t8Var.a(l7Var.f76577b, l7Var.f76587l.o("fail:install app denied"));
                    return;
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLaunchApplicationDirectly", "launchApplication, no weishi app, go download it", null);
                    com.tencent.mm.sdk.platformtools.x3.h(new g7(this));
                    return;
                }
            }
        }
        String str3 = l7Var.f76578c;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str3));
            intent.addFlags(268435456);
            List listW1 = com.tencent.mm.sdk.platformtools.x8.w1(t8Var.getF139119d(), intent);
            if ((listW1 != null && !listW1.isEmpty()) || com.tencent.mm.sdk.platformtools.x8.v0(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
                if (TextUtils.isEmpty(intent.getPackage()) && listW1 != null && listW1.size() == 1) {
                    ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
                    ResolveInfo resolveInfo = (ResolveInfo) listW1.get(0);
                    ((cs.c) i0Var).getClass();
                    strN = com.tencent.mm.pluginsdk.model.app.w.n(resolveInfo);
                } else {
                    strN = intent.getPackage();
                }
                String str4 = com.tencent.mm.sdk.platformtools.a3.f181961b;
                if (str4 == null) {
                    str4 = "";
                }
                if (!str4.equals(strN)) {
                    com.tencent.mm.sdk.platformtools.x3.h(new i7(this, intent, hr3Var, new t7(new h7(this))));
                    return;
                }
            }
        }
        JsApiLaunchApplicationDirectly$LaunchApplicationTask jsApiLaunchApplicationDirectly$LaunchApplicationTask = new JsApiLaunchApplicationDirectly$LaunchApplicationTask(t8Var.getRuntime().U());
        jsApiLaunchApplicationDirectly$LaunchApplicationTask.f74138m = str2;
        jsApiLaunchApplicationDirectly$LaunchApplicationTask.f74139n = str;
        jsApiLaunchApplicationDirectly$LaunchApplicationTask.f74140o = l7Var.f76586k;
        jsApiLaunchApplicationDirectly$LaunchApplicationTask.f74141p = l7Var.f76585j;
        jsApiLaunchApplicationDirectly$LaunchApplicationTask.f74137i = hr3Var.f400985f;
        jsApiLaunchApplicationDirectly$LaunchApplicationTask.f74143r = new j7(this, jsApiLaunchApplicationDirectly$LaunchApplicationTask);
        ((HashSet) AppBrandProxyTransparentUIProcessTask.f73950h).add(jsApiLaunchApplicationDirectly$LaunchApplicationTask);
        jsApiLaunchApplicationDirectly$LaunchApplicationTask.a();
    }
}
