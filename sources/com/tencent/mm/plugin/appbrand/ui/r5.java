package com.tencent.mm.plugin.appbrand.ui;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import com.tencent.luggage.sdk.config.AppBrandInitWindowConfig;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.cf;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.plugin.appbrand.launching.report.AppBrandRuntimeReloadReportBundle;
import com.tencent.mm.plugin.appbrand.page.capsulebar.BaseAppBrandSingleCloseCapsuleBar;
import com.tencent.mm.ui.oj;

/* loaded from: classes8.dex */
public abstract class r5 {

    /* renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f84754a = new q5();

    /* renamed from: b, reason: collision with root package name */
    public static final t0.b f84755b = new t0.b();

    public static tc a(Context context, com.tencent.mm.plugin.appbrand.k6 k6Var) {
        Bitmap bitmap = (Bitmap) f84755b.remove(k6Var);
        if (bitmap != null && !bitmap.isRecycled()) {
            AppBrandRuntimeReloadReportBundle appBrandRuntimeReloadReportBundle = k6Var.a0().Q1;
            return new c7(context, bitmap, appBrandRuntimeReloadReportBundle != null ? appBrandRuntimeReloadReportBundle.f80273e : null);
        }
        sc scVarC = c(context, k6Var.a0());
        if (scVarC != null) {
            scVarC.setRuntime(k6Var);
            return scVarC;
        }
        if (k6Var.a0().n() == h21.f3.TRANSPARENT) {
            return new ka(b(context));
        }
        if ("wxb1320569c2a2b6d2".equals(k6Var.f70470m) && 1190 == k6Var.D1()) {
            return new ka(b(context));
        }
        if (k21.t.b(k6Var)) {
            return new k21.n(b(context), k6Var);
        }
        if (!t8.o(k6Var) && !cf.a(k6Var) && !k6Var.t0()) {
            if (k6Var.M1()) {
                v4 v4Var = new v4(b(context), k6Var);
                return k6Var.b0() ? new g(b(context), k6Var, v4Var, k6Var.f79168p2) : v4Var;
            }
            b9 b9VarD = d(context, k6Var, k6Var.a0().f72882u2);
            b9VarD.setLabelInjector(new p5(k6Var));
            return k6Var.b0() ? new g(b(context), k6Var, b9VarD, k6Var.f79168p2) : b9VarD;
        }
        e6 f4Var = k6Var.M1() ? new f4(b(context), k6Var, k6Var.a0().N) : new e6(b(context), k6Var, k6Var.a0().N);
        if (k6Var.t0()) {
            HalfScreenConfig halfScreenConfig = k6Var.a0().D1;
            if (halfScreenConfig.f72946q == h21.f2.f258169d) {
                b9 b9VarD2 = d(context, k6Var, halfScreenConfig.b());
                BaseAppBrandSingleCloseCapsuleBar baseAppBrandSingleCloseCapsuleBarA = cb1.c0.f21508a.a(k6Var, b(context), true);
                HalfScreenConfig.CustomSubjectInfo customSubjectInfo = halfScreenConfig.F;
                if (customSubjectInfo != HalfScreenConfig.CustomSubjectInfo.f72965f) {
                    baseAppBrandSingleCloseCapsuleBarA.setTitle(customSubjectInfo.f72966d);
                    baseAppBrandSingleCloseCapsuleBarA.setWxaIconUrl(customSubjectInfo.f72967e);
                    b9VarD2.m(customSubjectInfo.f72967e, customSubjectInfo.f72966d);
                } else {
                    baseAppBrandSingleCloseCapsuleBarA.setTitle(k6Var.a0().f72849e);
                    baseAppBrandSingleCloseCapsuleBarA.setWxaIconUrl(k6Var.a0().f72850f);
                }
                baseAppBrandSingleCloseCapsuleBarA.setCloseBtnListener(new o5(k6Var));
                if (halfScreenConfig.D != h21.e2.f258156e) {
                    b9VarD2.setActionBar(baseAppBrandSingleCloseCapsuleBarA);
                } else {
                    View viewFindViewById = b9VarD2.C.findViewById(R.id.a0n);
                    if (viewFindViewById != null) {
                        b9VarD2.C.removeView(viewFindViewById);
                    }
                }
                b9VarD2.C(true);
                return b9VarD2;
            }
            f4Var.setBackButtonVisibility(halfScreenConfig.B);
            f4Var.C(true);
        }
        return f4Var;
    }

    public static Context b(Context context) {
        if (context == null) {
            context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        }
        if (com.tencent.mm.sdk.platformtools.a3.q() ? false : ((Boolean) f84754a.get()).booleanValue()) {
            context = com.tencent.mm.plugin.appbrand.page.u.b(context, true);
        }
        return com.tencent.mm.sdk.platformtools.a3.q() ? new MutableContextWrapper(context) : context;
    }

    public static sc c(Context context, AppBrandInitConfigWC appBrandInitConfigWC) {
        Bitmap bitmapF;
        if (appBrandInitConfigWC.n() == h21.f3.TRANSPARENT) {
            AppBrandInitWindowConfig appBrandInitWindowConfig = appBrandInitConfigWC.f28803t1;
            String str = appBrandInitWindowConfig == null ? null : appBrandInitWindowConfig.f28821g;
            if (com.tencent.mm.vfs.w6.k(str) && appBrandInitConfigWC.U1) {
                try {
                    bitmapF = com.tencent.mm.sdk.platformtools.x.F(str, null);
                } catch (Exception unused) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandLoadingSplashFactory", "createSnapshotDisplayLoadingSplash for transparent window, but get bitmap failed, appId:%s", appBrandInitConfigWC.f72848d);
                    bitmapF = null;
                }
                if (bitmapF != null && !bitmapF.isRecycled()) {
                    sc scVar = new sc(context, bitmapF, false);
                    scVar.F(0, !oj.C(), true);
                    return scVar;
                }
            }
            return null;
        }
        if (!appBrandInitConfigWC.U1 || !TextUtils.isEmpty(ue.a0.a(appBrandInitConfigWC.f72853i))) {
            return null;
        }
        if (!xc1.g.f422326f.a()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandLoadingSplashFactory", "createSnapshotDisplayLoadingSplash but switch off, appId:%s", appBrandInitConfigWC.f72848d);
            return null;
        }
        String str2 = appBrandInitConfigWC.f72868g2;
        if (com.tencent.mm.vfs.w6.k(str2)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandLoadingSplashFactory", "createScreenshotSplash with appId:%s, path:%s", appBrandInitConfigWC.f72848d, str2);
            Bitmap bitmapF2 = com.tencent.mm.sdk.platformtools.x.F(str2, null);
            if (bitmapF2 != null && !bitmapF2.isRecycled()) {
                return new sc(context, bitmapF2);
            }
        }
        return null;
    }

    public static b9 d(Context context, com.tencent.mm.plugin.appbrand.k6 k6Var, h21.q0 q0Var) {
        com.tencent.mm.plugin.appbrand.page.t tVarV = k6Var.V();
        tVarV.getClass();
        Context context2 = context == null ? com.tencent.mm.sdk.platformtools.a3.f181960a : context;
        kotlin.jvm.internal.o.d(context2);
        b9 b9Var = (b9) tVarV.f82000c.a(b9.class, tVarV.b(context2, b9.class));
        if (b9Var != null) {
            g7.a(b9Var.f84348z, b9Var.B, b9Var.A);
            b9Var.setTheme(q0Var);
            b9Var.L(k6Var);
        } else {
            b9Var = new b9(b(context), k6Var);
            b9Var.setTheme(q0Var);
        }
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_android_appbrand_loading_weak_net_tips, 0) == 1) {
            new com.tencent.mm.plugin.appbrand.b1(k6Var, b9Var);
        }
        return b9Var;
    }
}
