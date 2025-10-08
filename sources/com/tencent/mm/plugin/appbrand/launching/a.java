package com.tencent.mm.plugin.appbrand.launching;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import com.tencent.mm.modelappbrand.LaunchParamsOptional;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;

/* loaded from: classes8.dex */
public abstract class a implements com.tencent.mm.plugin.appbrand.launching.precondition.x {
    public final boolean a(Context context, LaunchParcel launchParcel) {
        boolean z16;
        AppBrandLaunchReferrer appBrandLaunchReferrer;
        g5 g5Var = g5.f79741a;
        boolean zE = g5Var.e();
        boolean zD = g5Var.d(launchParcel.f80016e);
        Object[] objArr = new Object[6];
        objArr[0] = context;
        objArr[1] = launchParcel.f80015d;
        objArr[2] = launchParcel.f80016e;
        objArr[3] = Boolean.valueOf(zE);
        objArr[4] = Boolean.valueOf(zD);
        AppBrandStatObject appBrandStatObject = launchParcel.f80024o;
        objArr[5] = Integer.valueOf(appBrandStatObject == null ? 0 : appBrandStatObject.f82713f);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.Precondition.AbstractLaunchEntry", "start(context: %s, username:%s, appId:%s), forcedOpenWxaAppTypedDemo:%b forcedOpenWxaAppDevDemo:%b, scene:%d", objArr);
        String str = launchParcel.f80015d;
        if (str != null) {
            launchParcel.f80015d = ym5.l.u(str);
        }
        String str2 = launchParcel.f80016e;
        if (str2 != null) {
            launchParcel.f80016e = ym5.l.u(str2);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.Precondition.AbstractLaunchEntry", "start(context: %s, username:%s, appId:%s), forcedOpenWxaAppTypedDemo:%b forcedOpenWxaAppDevDemo:%b", context, launchParcel.f80015d, launchParcel.f80016e, Boolean.valueOf(zE), Boolean.valueOf(zD));
        if (com.tencent.mm.sdk.platformtools.x8.K0(launchParcel.f80015d) && com.tencent.mm.sdk.platformtools.x8.K0(launchParcel.f80016e)) {
            return false;
        }
        AppBrandStatObject appBrandStatObject2 = launchParcel.f80024o;
        TypedArray typedArrayObtainStyledAttributes = null;
        if (appBrandStatObject2 != null && 1167 == appBrandStatObject2.f82713f && ((appBrandLaunchReferrer = launchParcel.f80025p) == null || ym5.l.e(appBrandLaunchReferrer.f72895e))) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.Precondition.AbstractLaunchEntry", "start from 1167(wx h5 open tag) but get null WebView appId", null);
        }
        if (zD) {
            launchParcel.f80018g = 1;
        }
        if (zE) {
            launchParcel.f80018g = 2;
        }
        if (vt0.h.f385975a.b(launchParcel.f80015d, launchParcel.f80016e)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.Precondition.AbstractLaunchEntry", "johnjh litegame add coverWidgetImpClassName", null);
            if (launchParcel.F != 1) {
                new k31.d();
                launchParcel.S = k31.d.class.getName();
            }
        }
        launchParcel.P = com.tencent.luggage.sdk.launching.p.LEGACY;
        launchParcel.d();
        Activity activityA = mt4.a.a(context);
        if (activityA != null) {
            context = activityA;
        }
        if (context == null || (((z16 = context instanceof Activity)) && ((Activity) context).isFinishing())) {
            context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        } else if (z16) {
            try {
                try {
                    typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{R.attr.windowIsTranslucent});
                    if (!typedArrayObtainStyledAttributes.getBoolean(0, false)) {
                        tw4.f.b((Activity) context);
                    }
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrand.Precondition.AbstractLaunchEntry", e16, "convertActivityFromTranslucent %s", context.getClass().getSimpleName());
                    if (typedArrayObtainStyledAttributes != null) {
                    }
                }
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th6) {
                if (typedArrayObtainStyledAttributes != null) {
                    typedArrayObtainStyledAttributes.recycle();
                }
                throw th6;
            }
        }
        return d(context, launchParcel);
    }

    public final boolean b(Context context, String str, String str2, String str3, int i16, int i17, AppBrandStatObject appBrandStatObject, AppBrandLaunchReferrer appBrandLaunchReferrer, LaunchParamsOptional launchParamsOptional) {
        return c(context, str, str2, str3, i16, i17, appBrandStatObject, appBrandLaunchReferrer, launchParamsOptional, "", "");
    }

    public boolean c(Context context, String str, String str2, String str3, int i16, int i17, AppBrandStatObject appBrandStatObject, AppBrandLaunchReferrer appBrandLaunchReferrer, LaunchParamsOptional launchParamsOptional, String str4, String str5) {
        LaunchParcel launchParcel = new LaunchParcel();
        launchParcel.f80015d = str;
        launchParcel.f80016e = str2;
        launchParcel.f80020i = str3 == null ? null : str3.trim();
        if (com.tencent.mm.plugin.appbrand.appcache.g0.b(i16) || com.tencent.mm.plugin.appbrand.appcache.g0.a(i16)) {
            launchParcel.f80018g = i16;
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.Precondition.AbstractLaunchEntry", "start with invalid versionType[%d], use 0 instead, stack=%s", Integer.valueOf(i16), Log.getStackTraceString(new Throwable()));
            launchParcel.f80018g = 0;
        }
        launchParcel.f80017f = i17;
        launchParcel.f80024o = appBrandStatObject;
        launchParcel.f80025p = appBrandLaunchReferrer;
        launchParcel.f80028q = launchParamsOptional;
        if (launchParamsOptional != null && launchParamsOptional.f66313h != 0) {
            launchParcel.F = 1;
        }
        launchParcel.D = str4;
        launchParcel.E = str5;
        return a(context, launchParcel);
    }

    public abstract boolean d(Context context, LaunchParcel launchParcel);
}
