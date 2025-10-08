package com.tencent.mm.plugin.appbrand.jsapi.fakenative;

import com.tencent.mm.autogen.events.NavigateBackH5Event;
import com.tencent.mm.autogen.events.NavigateBackMiniProgramEvent;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import com.tencent.mm.plugin.appbrand.i6;
import com.tencent.mm.plugin.appbrand.jsapi.JsApiNavigateBackApplication$NavigateBackAppArgs;
import com.tencent.mm.plugin.appbrand.jsapi.c8;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.kd;
import com.tencent.mm.plugin.appbrand.nd;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import dl.lk;
import dl.mk;
import java.util.Objects;
import wq4.gv3;
import wq4.hv3;

/* loaded from: classes8.dex */
public abstract class z {
    public static void a(int i16, String str, String str2, String str3, String str4, i0 i0Var, boolean z16, String str5) {
        m2.j("MicroMsg.OpenBusinessViewUtil", "fetchBusinessAppInfoFromService businessType:%s, cacheKey:%s", str, str5);
        gv3 gv3Var = new gv3();
        gv3Var.f400329h = i16;
        gv3Var.f400325d = str;
        gv3Var.f400327f = str3;
        gv3Var.f400328g = str4;
        gv3Var.f400326e = str2;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 1268;
        lVar.f66576c = "/cgi-bin/mmbiz-bin/wxabusiness/launchbizwxaapp";
        lVar.f66574a = gv3Var;
        lVar.f66575b = new hv3();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(oVarA, new d0(i0Var, z16, str2, str5));
    }

    public static void b(k6 k6Var, String str, String str2, String str3, int i16) {
        c(k6Var, str, str2, str3, i16, null);
    }

    public static void c(final k6 k6Var, final String str, String str2, final String str3, final int i16, final Runnable runnable) {
        m2.j("MicroMsg.OpenBusinessViewUtil", "navigateBackApplication, refererAppId:%s, businessType:%s, errCode:%d", str, str3, Integer.valueOf(i16));
        final String str4 = k6Var == null ? null : k6Var.a0().f28806v;
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            str2 = "{}";
        }
        com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, new JsApiNavigateBackApplication$NavigateBackAppArgs(str, str2, str3, i16), c8.class, new com.tencent.mm.ipcinvoker.r() { // from class: com.tencent.mm.plugin.appbrand.jsapi.fakenative.z$$a
            @Override // com.tencent.mm.ipcinvoker.r
            public final void a(Object obj) {
                IPCBoolean iPCBoolean = (IPCBoolean) obj;
                final boolean z17 = iPCBoolean != null && iPCBoolean.f64400d;
                m2.j("MicroMsg.OpenBusinessViewUtil", "navigateBackApplication, refererAppId:%s, businessType:%s, errCode:%d, ok:%b", str, str3, Integer.valueOf(i16), Boolean.valueOf(z17));
                final String str5 = str4;
                if (ym5.l.e(str5)) {
                    return;
                }
                final k6 k6Var2 = k6Var;
                Objects.requireNonNull(k6Var2);
                final Runnable runnable2 = runnable;
                k6Var2.g1(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.jsapi.fakenative.z$$b
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str6 = str5;
                        k6 k6Var3 = k6Var2;
                        boolean z18 = z17;
                        Runnable runnable3 = runnable2;
                        if (ym5.l.c(str6, k6Var3.a0().f28806v)) {
                            i6.a(k6Var3.f70470m).f73917m = z18;
                            if (runnable3 != null) {
                                runnable3.run();
                            }
                        }
                    }
                });
            }
        });
    }

    public static void d(k6 k6Var, h0 h0Var) {
        k6 k6Var2;
        nd ndVar;
        if (k6Var == null) {
            return;
        }
        int i16 = i6.b(k6Var.f70470m).f73914j;
        String str = i6.b(k6Var.f70470m).f73913i;
        m2.j("MicroMsg.OpenBusinessViewUtil", "navigateBackCancelResultIfNeed, appId:%s, businessType:%s, launchScene:%s, reason:%s", k6Var.f70470m, str, Integer.valueOf(i16), h0Var);
        if (x8.K0(str)) {
            return;
        }
        if (i16 == 2) {
            if (i6.b(k6Var.f70470m).f73915k) {
                return;
            }
            m2.j("MicroMsg.OpenBusinessViewUtil", "navigateBackCancelResultIfNeed, return cancel to H5, businessType:%s", str);
            e(str, null, -3);
            return;
        }
        if (i16 == 4) {
            if (i6.b(k6Var.f70470m).f73917m) {
                return;
            }
            m2.j("MicroMsg.OpenBusinessViewUtil", "navigateBackCancelResultIfNeed, return cancel to Application, businessType:%s", str);
            if (k6Var.a0().D == null || x8.K0(k6Var.a0().D.f72895e)) {
                return;
            }
            b(k6Var, k6Var.a0().D.f72895e, null, str, -2);
            i6.a(k6Var.f70470m).f73917m = true;
            return;
        }
        if (i16 != 1 || i6.b(k6Var.f70470m).f73916l) {
            return;
        }
        if (h0.DetachFromStack == h0Var) {
            try {
                k6Var2 = (k6) k6Var.f0();
            } catch (Error unused) {
                k6Var2 = (k6) k6Var.f70471n;
            }
            kd kdVar = (k6Var2 == null || (ndVar = k6Var2.f70487v1) == null) ? null : ndVar.f81087d;
            if (kdVar instanceof c) {
                c cVar = (c) kdVar;
                if (cVar.f76163d == k6Var && cVar.f76164e && cVar.f76166g != null) {
                    m2.j("MicroMsg.OpenBusinessViewUtil", "navigateBackCancelResultIfNeed, ignore for sticky, host:%s, this:%s", k6Var2.f70470m, k6Var.f70470m);
                    return;
                }
            }
        }
        m2.j("MicroMsg.OpenBusinessViewUtil", "navigateBackCancelResultIfNeed, return cancel to MiniProgram, businessType:%s", str);
        f(k6Var, str, -3, null);
    }

    public static void e(String str, String str2, int i16) {
        m2.j("MicroMsg.OpenBusinessViewUtil", "navigateBackH5, businessType:%s, errCode:%d", str, Integer.valueOf(i16));
        if (!a3.q()) {
            new OpenBusinessViewUtil$NavigateBackH5Task(str, str2, i16).d();
            return;
        }
        NavigateBackH5Event navigateBackH5Event = new NavigateBackH5Event();
        lk lkVar = navigateBackH5Event.f51860g;
        lkVar.getClass();
        lkVar.f213521a = i16;
        lkVar.f213522b = str2;
        navigateBackH5Event.e();
    }

    public static void f(AppBrandRuntime appBrandRuntime, String str, int i16, String str2) {
        AppBrandRuntime appBrandRuntimeF0;
        m2.j("MicroMsg.OpenBusinessViewUtil", "navigateBackMiniProgram, businessType:%s, errCode:%d", str, Integer.valueOf(i16));
        NavigateBackMiniProgramEvent navigateBackMiniProgramEvent = new NavigateBackMiniProgramEvent();
        k6 k6Var = (k6) appBrandRuntime;
        if (k6Var.D1() == 1038) {
            try {
                appBrandRuntimeF0 = appBrandRuntime.f0();
            } catch (Error unused) {
                appBrandRuntimeF0 = appBrandRuntime.f70471n;
            }
            if (appBrandRuntimeF0 != null) {
                navigateBackMiniProgramEvent.f51861g.f213593d = appBrandRuntimeF0.f70470m;
            }
        } else {
            navigateBackMiniProgramEvent.f51861g.f213593d = k6Var.a0().D.f72895e;
        }
        mk mkVar = navigateBackMiniProgramEvent.f51861g;
        mkVar.f213590a = i16;
        mkVar.f213591b = str;
        mkVar.f213592c = str2;
        navigateBackMiniProgramEvent.e();
    }

    public static void g(k6 k6Var) {
        if (k6Var == null) {
            return;
        }
        AppBrandLaunchReferrer appBrandLaunchReferrer = k6Var.a0().D;
        if (appBrandLaunchReferrer == null || x8.K0(appBrandLaunchReferrer.f72902o)) {
            m2.j("MicroMsg.OpenBusinessViewUtil", "recordOpenBusinessViewInfo, referrer businessType is null", null);
            return;
        }
        String str = k6Var.f70470m;
        i6.a(str).f73914j = appBrandLaunchReferrer.f72894d;
        i6.a(str).f73913i = appBrandLaunchReferrer.f72902o;
        i6.a(str).f73915k = false;
        i6.a(str).f73917m = false;
        i6.a(str).f73916l = false;
        m2.j("MicroMsg.OpenBusinessViewUtil", "recordOpenBusinessViewInfo, app:%s, businessType:%s, launchScene:%s", str, appBrandLaunchReferrer.f72902o, Integer.valueOf(appBrandLaunchReferrer.f72894d));
    }

    public static void h(int i16, String str, String str2, String str3, String str4, i0 i0Var) {
        String str5 = str + "_" + i16;
        m2.j("MicroMsg.OpenBusinessViewUtil", "transBusinessAppInfo cacheKey:%s", str5);
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new IPCString(str5), f0.class, new a0(i16, str, str2, str3, str4, i0Var, str5));
    }
}
