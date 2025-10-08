package com.tencent.mm.plugin.appbrand.jsapi;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyTransparentUIProcessTask;
import java.security.NoSuchAlgorithmException;
import java.util.HashSet;
import java.util.List;
import wq4.hr3;

/* loaded from: classes15.dex */
public class z6 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f79030d;

    /* renamed from: e */
    public final /* synthetic */ int f79031e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.modelbase.o f79032f;

    /* renamed from: g */
    public final /* synthetic */ a7 f79033g;

    public z6(a7 a7Var, int i16, int i17, com.tencent.mm.modelbase.o oVar) {
        this.f79033g = a7Var;
        this.f79030d = i16;
        this.f79031e = i17;
        this.f79032f = oVar;
    }

    @Override // java.lang.Runnable
    public void run() throws NoSuchAlgorithmException {
        Signature[] signatureArrA;
        Signature signature;
        String strN;
        int i16 = this.f79030d;
        a7 a7Var = this.f79033g;
        if (i16 != 0 || this.f79031e != 0) {
            a7Var.f74276a.a(a7Var.f74277b, a7Var.f74285j.o("fail:check fail"));
            return;
        }
        hr3 hr3Var = (hr3) this.f79032f.f66621b.f66604a;
        int i17 = hr3Var.f400984e;
        if (i17 != 0) {
            if (i17 != 2) {
                a7Var.f74276a.a(a7Var.f74277b, a7Var.f74285j.o("fail:check fail 1"));
                return;
            } else {
                a7Var.f74276a.a(a7Var.f74277b, a7Var.f74285j.o("fail:check fail forbidden scene 2"));
                return;
            }
        }
        e7 e7Var = new e7(new w6(this));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLaunchApplication", "launchApplication check result(showType : %d, errCode : %d)", Integer.valueOf(hr3Var.f400985f), Integer.valueOf(hr3Var.f400984e));
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(a7Var.f74278c);
        com.tencent.mm.plugin.appbrand.t8 t8Var = a7Var.f74276a;
        if (!zK0) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(a7Var.f74278c));
            intent.addFlags(268435456);
            List listW1 = com.tencent.mm.sdk.platformtools.x8.w1(t8Var.getF139119d(), intent);
            if (listW1 != null && !listW1.isEmpty()) {
                if (TextUtils.isEmpty(intent.getPackage()) && listW1.size() == 1) {
                    ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
                    ResolveInfo resolveInfo = (ResolveInfo) listW1.get(0);
                    ((cs.c) i0Var).getClass();
                    strN = com.tencent.mm.pluginsdk.model.app.w.n(resolveInfo);
                } else {
                    strN = intent.getPackage();
                }
                String str = com.tencent.mm.sdk.platformtools.a3.f181961b;
                if (str == null) {
                    str = "";
                }
                if (!str.equals(strN)) {
                    com.tencent.mm.sdk.platformtools.x3.h(new x6(this, intent, hr3Var, e7Var));
                    return;
                }
            }
        }
        String str2 = a7Var.f74280e;
        boolean zK02 = com.tencent.mm.sdk.platformtools.x8.K0(str2);
        Bundle bundle = a7Var.f74279d;
        String str3 = a7Var.f74282g;
        if (!zK02) {
            String str4 = a7Var.f74281f;
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str4) && (signatureArrA = com.tencent.mm.pluginsdk.model.app.c.a(t8Var.p0(), str2, false)) != null && (signature = signatureArrA[0]) != null) {
                String strG = rj.k.g(signature.toByteArray());
                if (strG == null || !strG.equalsIgnoreCase(str4)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLaunchApplication", "launchApplication signature not match", null);
                } else {
                    try {
                        Intent launchIntentForPackage = com.tencent.mm.sdk.platformtools.a3.f181960a.getPackageManager().getLaunchIntentForPackage(str2);
                        if (launchIntentForPackage != null) {
                            Bundle bundle2 = new Bundle();
                            com.tencent.mm.pluginsdk.model.app.k1.i(bundle2, str3);
                            launchIntentForPackage.putExtras(bundle2);
                            launchIntentForPackage.addFlags(268435456);
                            ds.i0 i0Var2 = (ds.i0) bv4.n0.c(ds.i0.class);
                            Activity activityP0 = t8Var.p0();
                            ((cs.c) i0Var2).getClass();
                            e7Var.b(com.tencent.mm.pluginsdk.model.app.w.u(activityP0, launchIntentForPackage, null, e7Var, bundle));
                            return;
                        }
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiLaunchApplication", "launchApplication getLaunchIntentForPackage, %s", e16.getMessage());
                    }
                }
            }
        }
        JsApiLaunchApplication$LaunchApplicationTask jsApiLaunchApplication$LaunchApplicationTask = new JsApiLaunchApplication$LaunchApplicationTask(t8Var.getRuntime().U());
        jsApiLaunchApplication$LaunchApplicationTask.f74116m = a7Var.f74283h;
        jsApiLaunchApplication$LaunchApplicationTask.f74117n = str3;
        jsApiLaunchApplication$LaunchApplicationTask.f74118o = a7Var.f74284i;
        jsApiLaunchApplication$LaunchApplicationTask.f74119p = bundle;
        jsApiLaunchApplication$LaunchApplicationTask.f74115i = hr3Var.f400985f;
        jsApiLaunchApplication$LaunchApplicationTask.f74121r = new y6(this, jsApiLaunchApplication$LaunchApplicationTask);
        ((HashSet) AppBrandProxyTransparentUIProcessTask.f73950h).add(jsApiLaunchApplication$LaunchApplicationTask);
        jsApiLaunchApplication$LaunchApplicationTask.a();
    }
}
