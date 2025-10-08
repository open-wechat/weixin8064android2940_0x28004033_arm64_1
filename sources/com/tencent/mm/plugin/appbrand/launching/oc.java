package com.tencent.mm.plugin.appbrand.launching;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.Window;
import com.tencent.luggage.sdk.config.AppBrandInitWindowConfig;
import com.tencent.mm.R;
import com.tencent.mm.modelappbrand.LaunchParamsOptional;
import com.tencent.mm.plugin.appbrand.app.PluginAppBrand;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import java.util.ArrayList;
import java.util.Iterator;

@cv4.b(dependencies = {PluginAppBrand.class})
/* loaded from: classes8.dex */
public final class oc extends bv4.w implements com.tencent.mm.plugin.appbrand.service.b5 {

    /* renamed from: d */
    public boolean f79992d = false;

    /* renamed from: e */
    public com.tencent.mm.ui.widget.dialog.r3 f79993e;

    /* JADX WARN: Removed duplicated region for block: B:47:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Ba(android.content.Context r10, java.lang.String r11, java.lang.String r12, int r13, int r14, java.lang.String r15, com.tencent.mm.plugin.appbrand.report.AppBrandStatObject r16, java.lang.String r17) {
        /*
            r9 = this;
            com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer r7 = new com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer
            r7.<init>()
            r6 = r16
            int r0 = r6.f82713f
            r1 = 1020(0x3fc, float:1.43E-42)
            if (r0 == r1) goto L38
            r1 = 1043(0x413, float:1.462E-42)
            if (r0 == r1) goto L38
            r1 = 1055(0x41f, float:1.478E-42)
            if (r0 == r1) goto L34
            r1 = 1069(0x42d, float:1.498E-42)
            if (r0 == r1) goto L30
            r1 = 1082(0x43a, float:1.516E-42)
            if (r0 == r1) goto L38
            r1 = 1102(0x44e, float:1.544E-42)
            if (r0 == r1) goto L38
            r1 = 1346(0x542, float:1.886E-42)
            if (r0 == r1) goto L30
            r1 = 1035(0x40b, float:1.45E-42)
            if (r0 == r1) goto L38
            r1 = 1036(0x40c, float:1.452E-42)
            if (r0 == r1) goto L30
        L2d:
            r0 = r17
            goto L3c
        L30:
            r0 = 4
            r7.f72894d = r0
            goto L2d
        L34:
            r0 = 2
            r7.f72894d = r0
            goto L2d
        L38:
            r0 = 5
            r7.f72894d = r0
            goto L2d
        L3c:
            r7.f72895e = r0
            r8 = 0
            r0 = r10
            r1 = r11
            r2 = r12
            r3 = r15
            r4 = r13
            r5 = r14
            r6 = r16
            com.tencent.mm.plugin.appbrand.launching.AppBrandLaunchProxyUI.V6(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.launching.oc.Ba(android.content.Context, java.lang.String, java.lang.String, int, int, java.lang.String, com.tencent.mm.plugin.appbrand.report.AppBrandStatObject, java.lang.String):void");
    }

    public void Ca(Context context, String str, String str2, String str3, int i16, String str4, int i17) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
            return;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str3) || com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WeAppLauncher", "targetAppId %s referrerAppId %s, Null Or Nil", null);
            return;
        }
        AppBrandStatObject appBrandStatObject = new AppBrandStatObject();
        appBrandStatObject.f82713f = 1055;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(eo.r0.a(str == null ? "" : str));
        sb6.append(":");
        sb6.append(str2);
        sb6.append(":");
        sb6.append(i17);
        appBrandStatObject.f82714g = sb6.toString();
        AppBrandLaunchReferrer appBrandLaunchReferrer = new AppBrandLaunchReferrer();
        appBrandLaunchReferrer.f72895e = str2;
        appBrandLaunchReferrer.f72894d = 2;
        appBrandLaunchReferrer.f72899i = str;
        AppBrandLaunchProxyUI.V6(context, null, str3, str4, i16, -1, appBrandStatObject, appBrandLaunchReferrer, null);
        String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
    }

    public void Fa(Context context, String str, String str2, int i16, int i17, String str3, AppBrandStatObject appBrandStatObject) {
        AppBrandLaunchProxyUI.V6(context, str, str2, str3, i16, i17, appBrandStatObject, null, null);
    }

    public void Ia(Context context, j11.w0 w0Var) {
        Activity activityA;
        Window window;
        g5 g5Var = g5.f79741a;
        try {
            g5Var.a(w0Var);
            if (w0Var.X != null && !vt0.h.f385975a.b(w0Var.f275950a, w0Var.f275952b)) {
                w0Var.G = new HalfScreenConfig(true, -2, null, false, new HalfScreenConfig.BackgroundShapeConfig(is4.a.f(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.c9), true, true, false, false, 24, null), false, null, h21.a2.f258100d, false, false, null, null, false, true, null, false, 0, null, -2, 0, 0, false, false, false, null, false, null, 0, false, null, true, 0, false, false, false, false, null, null, null, false, null, null, false, -1342448020, 2043, null);
            }
            com.tencent.mm.plugin.appbrand.launching.precondition.x xVar = com.tencent.mm.plugin.appbrand.launching.precondition.x.f80161a;
            LaunchParcel launchParcelG = g5Var.g(w0Var);
            if (h21.f3.TRANSPARENT == w0Var.H && (activityA = mt4.a.a(context)) != null && (window = activityA.getWindow()) != null) {
                AppBrandInitWindowConfig appBrandInitWindowConfig = launchParcelG.K;
                if (appBrandInitWindowConfig == null) {
                    appBrandInitWindowConfig = new AppBrandInitWindowConfig(false, 0, null, null, false, null, null, 127, null);
                }
                launchParcelG.K = appBrandInitWindowConfig;
                appBrandInitWindowConfig.f28818d = true;
                appBrandInitWindowConfig.f28819e = window.getNavigationBarColor();
            }
            ((a) xVar).a(context, launchParcelG);
        } catch (Exception e16) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrand.ExportWxaInstrumentation", e16, "", new Object[0]);
        }
    }

    public void Ka(Context context, String str, String str2, String str3, int i16, com.tencent.mm.plugin.appbrand.service.a5 a5Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeAppLauncher", "openBusinessViewByOpenSdk isMain[%b]", Boolean.valueOf(com.tencent.mm.sdk.platformtools.x3.e()));
        lc lcVar = new lc(this, a5Var);
        this.f79992d = false;
        mc mcVar = new mc(this, lcVar, str, str2);
        ga();
        this.f79993e = tw4.e1.P(context, context.getString(R.string.yv), context.getString(R.string.zq), true, true, mcVar);
        com.tencent.mm.plugin.appbrand.jsapi.fakenative.z.h(1, str2, str3, str, null, new nc(this, lcVar, str, str2, i16));
    }

    public void Ma(Context context, String str, String str2, String str3, String str4, int i16, int i17) {
        this.f79992d = false;
        jc jcVar = new jc(this, str3);
        ga();
        this.f79993e = tw4.e1.P(context, context.getString(R.string.yv), context.getString(R.string.zq), true, true, jcVar);
        com.tencent.mm.plugin.appbrand.jsapi.fakenative.z.h(2, str3, str4, str2, str, new kc(this, str3, str, str2, i17, context, i16));
    }

    public void Na(j11.z0 uiCallback) {
        if (uiCallback != null) {
            dd ddVar = dd.f79685a;
            kotlin.jvm.internal.o.g(uiCallback, "uiCallback");
            SparseIntArray sparseIntArray = dd.f79687c;
            synchronized (sparseIntArray) {
                sparseIntArray.put(uiCallback.hashCode(), 1);
            }
        }
    }

    public void Pa(j11.w0 w0Var, j11.v0 v0Var) {
        if (w0Var == null) {
            return;
        }
        com.tencent.mm.plugin.appbrand.u1.f84046a.a(w0Var, v0Var);
    }

    public boolean aa(String appId, int i16) {
        g5 g5Var = g5.f79741a;
        if (g5Var.d(appId) || g5Var.e()) {
            i16 = -1;
        }
        com.tencent.mm.plugin.appbrand.task.s0 s0VarB = com.tencent.mm.plugin.appbrand.task.s0.B();
        kotlin.jvm.internal.o.g(appId, "appId");
        return s0VarB.c(appId, i16) != null;
    }

    public void da() {
        Iterator it = ((ArrayList) com.tencent.mm.plugin.appbrand.task.s0.B().a()).iterator();
        while (it.hasNext()) {
            com.tencent.luggage.sdk.processes.s sVar = (com.tencent.luggage.sdk.processes.s) it.next();
            if (!sVar.f29204e) {
                com.tencent.mm.plugin.appbrand.task.s0.B().s(sVar.f29200a, -1);
            }
        }
    }

    public void fa(String str, String str2, int i16, boolean z16) {
        String appId = TextUtils.isEmpty(str2) ? h21.q3.d(str) : str2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeAppLauncher", "closeWxaApp() identity:[%s | %s]->[%s | %s], versionType:%d, allowBackgroundRunning:%b", str, str2, str, appId, Integer.valueOf(i16), Boolean.valueOf(z16));
        if (TextUtils.isEmpty(appId)) {
            return;
        }
        if (!z16) {
            com.tencent.mm.plugin.appbrand.task.s0.B().s(appId, i16);
            return;
        }
        com.tencent.mm.plugin.appbrand.task.s0 s0VarB = com.tencent.mm.plugin.appbrand.task.s0.B();
        kotlin.jvm.internal.o.g(appId, "appId");
        s0VarB.i(appId, i16, new com.tencent.luggage.sdk.processes.k(s0VarB));
    }

    public final void ga() {
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f79993e;
        if (r3Var != null) {
            r3Var.dismiss();
            this.f79993e = null;
        }
    }

    public boolean ma() {
        return com.tencent.xweb.b.m().h("dis_set_back_ground_color", "tools", false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void sa(Context context, String str, String str2, boolean z16, rn0.q qVar, Bundle bundle) {
        int i16;
        int i17;
        AppBrandStatObject appBrandStatObject = new AppBrandStatObject();
        if ((bundle != null && bundle.getBoolean("stat_kf_guide", false)) == true) {
            appBrandStatObject.f82713f = 1157;
            appBrandStatObject.f82714g = str;
        } else {
            rn0.a aVar = (rn0.a) qVar.x(rn0.a.class);
            if (aVar == null || (i16 = aVar.M) <= 0) {
                appBrandStatObject.f82713f = 1036;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeAppLauncher", "launchByOpenSdkAppMessage use VISIT_SCENE_FROM_OPEN_SDK scene", null);
            } else {
                appBrandStatObject.f82713f = i16;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeAppLauncher", "launchByOpenSdkAppMessage use launchscene:%d", Integer.valueOf(i16));
            }
            StringBuilder sb6 = new StringBuilder();
            String str3 = qVar.f347415d;
            boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (str3 == null) {
                str3 = "";
            }
            sb6.append(str3);
            sb6.append(":");
            String str4 = qVar.f347439j;
            if (str4 == null) {
                str4 = "";
            }
            String strA = eo.r0.a(str4);
            if (strA == null) {
                strA = "";
            }
            sb6.append(strA);
            appBrandStatObject.f82714g = sb6.toString();
        }
        appBrandStatObject.f82711d = z16 ? 2 : 1;
        appBrandStatObject.f82712e = z16 ? String.format("%s:%s", str, str2) : str2;
        appBrandStatObject.f82724t = str;
        appBrandStatObject.f82725u = str2;
        appBrandStatObject.f82726v = 1;
        appBrandStatObject.f82723s = bundle.getString("stat_msg_id", "");
        LaunchParamsOptional launchParamsOptional = new LaunchParamsOptional();
        appBrandStatObject.f82721q = bundle.getInt("chat_type", -1);
        if (com.tencent.mm.sdk.platformtools.x8.K0(qVar.f347450l2)) {
            appBrandStatObject.f82714g += ":0";
        } else {
            launchParamsOptional.f66309d = str;
            launchParamsOptional.f66310e = qVar.f347450l2;
            appBrandStatObject.f82714g += ":1";
        }
        launchParamsOptional.f66313h = qVar.f347474r2;
        StringBuilder sb7 = new StringBuilder();
        sb7.append(appBrandStatObject.f82714g);
        sb7.append(":");
        String str5 = qVar.f347446k2;
        if (str5 == null) {
            str5 = "";
        }
        sb7.append(str5);
        appBrandStatObject.f82714g = sb7.toString();
        appBrandStatObject.f82714g += ":" + bundle.getInt("chat_type", -1);
        appBrandStatObject.f82714g += ":" + str;
        if (appBrandStatObject.f82713f == 1157) {
            StringBuilder sb8 = new StringBuilder();
            sb8.append(appBrandStatObject.f82714g);
            sb8.append(":");
            String str6 = qVar.f347415d;
            if (str6 == null) {
                str6 = "";
            }
            sb8.append(str6);
            appBrandStatObject.f82714g = sb8.toString();
        }
        int i18 = appBrandStatObject.f82713f;
        if ((i18 == 1036 || i18 == 1346) && ((i17 = bundle.getInt("stat_scene", 0)) == 2 || i17 == 1)) {
            h21.b5 b5VarDa = ((h21.m3) ((com.tencent.mm.plugin.appbrand.service.z4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.z4.class))).da(qVar.f347430g2);
            appBrandStatObject.f82714g += ":" + (vt0.f.g(qVar, b5VarDa) ? 1 : 0) + ":" + (vt0.f.f(qVar, b5VarDa) ? 1 : 0);
        }
        AppBrandLaunchReferrer appBrandLaunchReferrer = new AppBrandLaunchReferrer();
        appBrandLaunchReferrer.f72894d = 4;
        appBrandLaunchReferrer.f72895e = qVar.f347415d;
        String str7 = z16 ? str : "";
        String str8 = qVar.f347430g2;
        String str9 = qVar.f347434h2;
        String str10 = qVar.f347426f2;
        int i19 = qVar.f347494w2;
        int i26 = qVar.f347498x2;
        int i27 = AppBrandLaunchProxyUI.f79475s;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str8) && com.tencent.mm.sdk.platformtools.x8.K0(str9)) {
            return;
        }
        ((a) com.tencent.mm.plugin.appbrand.launching.precondition.x.f80161a).c(context, str8, str9, str10, i19, i26, appBrandStatObject, appBrandLaunchReferrer, launchParamsOptional, str7, str);
    }

    public void ya(Context context, String str, String str2, int i16, int i17, String str3, AppBrandStatObject appBrandStatObject, String str4, String str5) {
        AppBrandLaunchReferrer appBrandLaunchReferrer = new AppBrandLaunchReferrer();
        appBrandLaunchReferrer.f72894d = 7;
        appBrandLaunchReferrer.f72895e = str4;
        appBrandLaunchReferrer.f72904q = str5;
        AppBrandLaunchProxyUI.V6(context, str, str2, str3, i16, i17, appBrandStatObject, appBrandLaunchReferrer, null);
    }
}
