package com.tencent.mm.plugin.appbrand.jsapi.appdownload;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyTransparentUIProcessTask;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.security.NoSuchAlgorithmException;
import java.util.HashSet;
import java.util.List;
import wq4.hr3;

/* loaded from: classes15.dex */
public class z0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f74520d;

    /* renamed from: e */
    public final /* synthetic */ int f74521e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.modelbase.o f74522f;

    /* renamed from: g */
    public final /* synthetic */ a1 f74523g;

    public z0(a1 a1Var, int i16, int i17, com.tencent.mm.modelbase.o oVar) {
        this.f74523g = a1Var;
        this.f74520d = i16;
        this.f74521e = i17;
        this.f74522f = oVar;
    }

    @Override // java.lang.Runnable
    public void run() throws NoSuchAlgorithmException {
        Signature[] signatureArrA;
        Signature signature;
        String strN;
        int i16 = this.f74520d;
        a1 a1Var = this.f74523g;
        if (i16 != 0 || this.f74521e != 0) {
            a1Var.f74469a.a(a1Var.f74470b, a1Var.f74478j.o("fail:check fail"));
            return;
        }
        hr3 hr3Var = (hr3) this.f74522f.f66621b.f66604a;
        int i17 = hr3Var.f400984e;
        if (i17 != 0) {
            if (i17 != 2) {
                a1Var.f74469a.a(a1Var.f74470b, a1Var.f74478j.o("fail:check fail 1"));
                return;
            } else {
                a1Var.f74469a.a(a1Var.f74470b, a1Var.f74478j.o("fail:check fail forbidden scene 2"));
                return;
            }
        }
        e1 e1Var = new e1(new w0(this));
        m2.j("MicroMsg.JsApiLaunchApplicationForNative", "launchApplication check result(showType : %d, errCode : %d)", Integer.valueOf(hr3Var.f400985f), Integer.valueOf(hr3Var.f400984e));
        boolean zK0 = x8.K0(a1Var.f74471c);
        t8 t8Var = a1Var.f74469a;
        if (!zK0) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(a1Var.f74471c));
            intent.addFlags(268435456);
            List listW1 = x8.w1(t8Var.getF139119d(), intent);
            if ((listW1 != null && !listW1.isEmpty()) || x8.v0(a3.f181960a)) {
                if (TextUtils.isEmpty(intent.getPackage()) && listW1 != null && listW1.size() == 1) {
                    ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
                    ResolveInfo resolveInfo = (ResolveInfo) listW1.get(0);
                    ((cs.c) i0Var).getClass();
                    strN = com.tencent.mm.pluginsdk.model.app.w.n(resolveInfo);
                } else {
                    strN = intent.getPackage();
                }
                String str = a3.f181961b;
                if (str == null) {
                    str = "";
                }
                if (!str.equals(strN)) {
                    x3.h(new x0(this, intent, hr3Var, e1Var));
                    return;
                }
            }
        }
        String str2 = a1Var.f74473e;
        boolean zK02 = x8.K0(str2);
        Bundle bundle = a1Var.f74472d;
        String str3 = a1Var.f74475g;
        if (!zK02) {
            String str4 = a1Var.f74474f;
            if (!x8.K0(str4) && (signatureArrA = com.tencent.mm.pluginsdk.model.app.c.a(t8Var.p0(), str2, false)) != null && (signature = signatureArrA[0]) != null) {
                String strG = rj.k.g(signature.toByteArray());
                if (strG == null || !strG.equalsIgnoreCase(str4)) {
                    m2.j("MicroMsg.JsApiLaunchApplicationForNative", "launchApplication signature not match", null);
                } else {
                    try {
                        Intent launchIntentForPackage = a3.f181960a.getPackageManager().getLaunchIntentForPackage(str2);
                        if (launchIntentForPackage != null) {
                            Bundle bundle2 = new Bundle();
                            com.tencent.mm.pluginsdk.model.app.k1.i(bundle2, str3);
                            launchIntentForPackage.putExtras(bundle2);
                            launchIntentForPackage.addFlags(268435456);
                            ds.i0 i0Var2 = (ds.i0) bv4.n0.c(ds.i0.class);
                            Activity activityP0 = t8Var.p0();
                            ((cs.c) i0Var2).getClass();
                            e1Var.b(com.tencent.mm.pluginsdk.model.app.w.u(activityP0, launchIntentForPackage, null, e1Var, bundle));
                            return;
                        }
                    } catch (Exception e16) {
                        m2.e("MicroMsg.JsApiLaunchApplicationForNative", "launchApplication getLaunchIntentForPackage, %s", e16.getMessage());
                    }
                }
            }
        }
        JsApiLaunchApplicationForNative$LaunchApplicationTask jsApiLaunchApplicationForNative$LaunchApplicationTask = new JsApiLaunchApplicationForNative$LaunchApplicationTask(t8Var.getRuntime().U());
        jsApiLaunchApplicationForNative$LaunchApplicationTask.f74419m = a1Var.f74476h;
        jsApiLaunchApplicationForNative$LaunchApplicationTask.f74420n = str3;
        jsApiLaunchApplicationForNative$LaunchApplicationTask.f74421o = a1Var.f74477i;
        jsApiLaunchApplicationForNative$LaunchApplicationTask.f74422p = bundle;
        jsApiLaunchApplicationForNative$LaunchApplicationTask.f74418i = hr3Var.f400985f;
        jsApiLaunchApplicationForNative$LaunchApplicationTask.f74424r = new y0(this, jsApiLaunchApplicationForNative$LaunchApplicationTask);
        ((HashSet) AppBrandProxyTransparentUIProcessTask.f73950h).add(jsApiLaunchApplicationForNative$LaunchApplicationTask);
        jsApiLaunchApplicationForNative$LaunchApplicationTask.a();
    }
}
