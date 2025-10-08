package com.tencent.mm.plugin.appbrand.appcache;

import android.util.Pair;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.pointers.PInt;
import java.io.IOException;
import wq4.a07;
import wq4.b07;

/* loaded from: classes8.dex */
public enum q7 {
    ;

    public static void a(final boolean z16, final Runnable runnable) {
        ((rd5.t0) rd5.t0.f344539d).h(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.appcache.q7$$a
            @Override // java.lang.Runnable
            public final void run() {
                w8 w8VarW;
                int i16;
                if (z16) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibVersionChecker", "cgiCheckUpdate, force true", null);
                    q7.c(false);
                }
                boolean zA = rg0.j1.a();
                final Runnable runnable2 = runnable;
                if (!zA || rg0.m.s()) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaCommLibVersionChecker", "check MMCore null, skip", null);
                    if (runnable2 != null) {
                        runnable2.run();
                        return;
                    }
                    return;
                }
                Long l16 = (Long) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_APP_BRAND_PUBLIC_LIB_UPDATE_NEXT_TIME_SEC_LONG, 0L);
                long jI1 = com.tencent.mm.sdk.platformtools.x8.i1();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibVersionChecker", "check, nextSec = %d, nowSec = %d", l16, Long.valueOf(jI1));
                if (jI1 < l16.longValue()) {
                    if (runnable2 != null) {
                        runnable2.run();
                        return;
                    }
                    return;
                }
                com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
                final a07 a07Var = new a07();
                h7 h7Var = h7.f71173a;
                if (h7.f71175c) {
                    WxaCommonLibRecord wxaCommonLibRecordE = h7Var.e(true);
                    i16 = wxaCommonLibRecordE != null ? wxaCommonLibRecordE.f71017d : f8.f71145a;
                } else {
                    i16 = (com.tencent.mm.plugin.appbrand.app.h9.ga() == null || (w8VarW = com.tencent.mm.plugin.appbrand.app.h9.ga().W("@LibraryAppId", 0, ProviderConstants.API_COLNAME_FEATURE_VERSION)) == null) ? f8.f71145a : w8VarW.field_version;
                }
                a07Var.f394350d = i16;
                lVar.f66574a = a07Var;
                lVar.f66575b = new b07();
                lVar.f66576c = "/cgi-bin/mmbiz-bin/wxaapp/getpubliclibinfo";
                lVar.f66577d = com.tencent.mm.plugin.appbrand.jsapi.file.y1.CTRL_INDEX;
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(com.tencent.mm.plugin.appbrand.jsapi.bio.face.m.CTRL_INDEX, 0);
                ma5.g gVarJ = new r7(lVar).j();
                gVarJ.I(rg0.j1.b().f345549g);
                gVarJ.l(new a65.a() { // from class: com.tencent.mm.plugin.appbrand.appcache.q7$$b
                    @Override // a65.a
                    public final Object call(Object obj) {
                        a07 a07Var2 = a07Var;
                        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
                        if (fVar == null) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaCommLibVersionChecker", "respWrap is null", null);
                            return -1;
                        }
                        int i17 = fVar.f66520a;
                        int i18 = fVar.f66521b;
                        String str = fVar.f66522c;
                        b07 b07Var = (b07) fVar.f66523d;
                        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                        g0Var.idkeyStat(368L, 40L, 1L, false);
                        if (rg0.j1.a()) {
                            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_APP_BRAND_PUBLIC_LIB_UPDATE_NEXT_TIME_SEC_LONG, Long.valueOf(com.tencent.mm.sdk.platformtools.x8.i1() + 86400));
                        }
                        Runnable runnable3 = runnable2;
                        if (i17 == 0 && i18 == 0) {
                            g0Var.y(com.tencent.mm.plugin.appbrand.jsapi.bio.face.m.CTRL_INDEX, 1);
                            try {
                                q7.b(a07Var2.f394350d, b07Var, s7.CGI, runnable3);
                            } catch (RuntimeException e16) {
                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaCommLibVersionChecker", "onResp, e %s", e16);
                            }
                            return 0;
                        }
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaCommLibVersionChecker", "onResp, errType = %d, errCode = %d, errMsg = %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
                        g0Var.y(com.tencent.mm.plugin.appbrand.jsapi.bio.face.m.CTRL_INDEX, 2);
                        if (runnable3 != null) {
                            runnable3.run();
                        }
                        return 0;
                    }
                }).B();
            }
        }, "WxaCommLibVersionChecker");
    }

    public static void b(int i16, b07 b07Var, s7 s7Var, Runnable runnable) {
        Object obj;
        String strD;
        int iOrdinal = s7Var.ordinal();
        if (iOrdinal == 0) {
            if (b07Var.f395223i > 0) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(com.tencent.mm.plugin.appbrand.jsapi.bio.face.m.CTRL_INDEX, 3);
            }
            if (b07Var.f395222h > 0) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(com.tencent.mm.plugin.appbrand.jsapi.bio.face.m.CTRL_INDEX, 4);
            }
        } else if (iOrdinal == 2) {
            if (b07Var.f395223i > 0) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(com.tencent.mm.plugin.appbrand.jsapi.bio.face.m.CTRL_INDEX, 22);
            }
            if (b07Var.f395222h > 0) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(com.tencent.mm.plugin.appbrand.jsapi.bio.face.m.CTRL_INDEX, 23);
            }
        }
        int i17 = b07Var.f395223i;
        if (i17 != 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibVersionChecker", "skip update. need_update = ", Integer.valueOf(i17));
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        if (com.tencent.mm.plugin.appbrand.app.h9.ga() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaCommLibVersionChecker", "onResp, null storage", null);
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        PInt pInt = new PInt();
        h7 h7Var = h7.f71173a;
        boolean z16 = h7.f71175c;
        if (z16) {
            y6.f71673a.b(b07Var, pInt);
        } else {
            com.tencent.mm.plugin.appbrand.app.h9.ga().j(b07Var, pInt);
        }
        boolean z17 = pInt.value > 0;
        Pair pairA = WxaPkgIntegrityChecker.a(true, true);
        Object obj2 = pairA.first;
        boolean z18 = obj2 == u8.APP_BROKEN;
        boolean z19 = obj2 == u8.APP_NEED_MOVE;
        boolean z26 = obj2 == u8.APP_LOCAL_EXIST;
        if (z17) {
            int iOrdinal2 = s7Var.ordinal();
            if (iOrdinal2 == 0) {
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var.y(com.tencent.mm.plugin.appbrand.jsapi.bio.face.m.CTRL_INDEX, 5);
                g0Var.y(com.tencent.mm.plugin.appbrand.jsapi.bio.face.m.CTRL_INDEX, z18 ? 7 : 6);
            } else if (iOrdinal2 == 2) {
                com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var2.y(com.tencent.mm.plugin.appbrand.jsapi.bio.face.m.CTRL_INDEX, 24);
                g0Var2.y(com.tencent.mm.plugin.appbrand.jsapi.bio.face.m.CTRL_INDEX, z18 ? 26 : 25);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibVersionChecker", "onResp, requestUsingLibVersion %d, scene %s, needDownload = %b, version = %d, forceUpdate = %d, md5 = %s, url = %s, localMaxVersion = %d", Integer.valueOf(i16), s7Var.name(), Boolean.valueOf(z18), Integer.valueOf(b07Var.f395220f), Integer.valueOf(b07Var.f395222h), b07Var.f395219e, b07Var.f395218d, Integer.valueOf(z16 ? h7Var.f(true) : com.tencent.mm.plugin.appbrand.app.h9.ga().m("@LibraryAppId", 0)));
        if (z18) {
            if (i16 <= 0 || com.tencent.mm.sdk.platformtools.x8.K0(b07Var.f395224m)) {
                b5 b5VarDa = b5.da();
                b5VarDa.f71069d = -1;
                b5VarDa.f71070e = null;
            } else {
                b5 b5VarDa2 = b5.da();
                String str = b07Var.f395224m;
                b5VarDa2.f71069d = i16;
                b5VarDa2.f71070e = str;
            }
            b5.da().aa(true, runnable);
            p5 p5Var = new p5();
            p5Var.field_key = "@LibraryAppId";
            p5Var.field_version = b07Var.f395220f;
            if (!((q5) com.tencent.mm.plugin.appbrand.app.h9.Ma(q5.class)).get(p5Var, "key", ProviderConstants.API_COLNAME_FEATURE_VERSION)) {
                p5Var.field_updateTime = com.tencent.mm.sdk.platformtools.x8.i1();
                p5Var.field_scene = s7Var.ordinal() + 1;
                ((q5) com.tencent.mm.plugin.appbrand.app.h9.Ma(q5.class)).insert(p5Var);
            }
        } else if (z19) {
            if (z16) {
                h7Var.p();
            }
            w8 w8VarC = com.tencent.mm.plugin.appbrand.app.h9.ga().C("@LibraryAppId", b07Var.f395220f, 0, new String[0]);
            if (w8VarC != null && !com.tencent.mm.sdk.platformtools.x8.K0(w8VarC.field_pkgPath)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibVersionChecker", "lib need to move into new path, version: %d", Integer.valueOf(b07Var.f395220f));
                String str2 = w8VarC.field_pkgPath;
                String strG = n8.g(w8VarC.field_appId, str2);
                if (!com.tencent.mm.sdk.platformtools.x8.K0(strG)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibVersionChecker", "prepare to move wxapkg to new dir, legacy path: %s", str2);
                    if (com.tencent.mm.vfs.w6.y(str2, strG, true)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibVersionChecker", "move wxapkg to new dir success", null);
                        try {
                            strD = WxaPkgWrappingInfo.d(new com.tencent.mm.vfs.r6(strG));
                        } catch (IOException e16) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaCommLibVersionChecker", "get file md5 fail", e16);
                            strD = null;
                        }
                        if (strD == null) {
                            strD = "";
                        }
                        if (!strD.equals(w8VarC.field_versionMd5) && !strD.equals(w8VarC.field_NewMd5)) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaCommLibVersionChecker", "check md5 fail after file move", null);
                        } else if (com.tencent.mm.plugin.appbrand.app.h9.ga().H("@LibraryAppId", 0, b07Var.f395220f, strG)) {
                            ((y8) ((w3) bv4.n0.c(w3.class))).fa(str2);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibVersionChecker", "update dir success", null);
                        }
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaCommLibVersionChecker", "move wxapkg to new dir, move fail, new path: %s", strG);
                    }
                }
            }
        } else if (z26 && (obj = pairA.second) != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibVersionChecker", "find lib in public pkg storage, version: %d", Integer.valueOf(((WxaPkgWrappingInfo) obj).pkgVersion));
            if (z16) {
                v7 v7Var = new v7();
                String str3 = ((WxaPkgWrappingInfo) pairA.second).pkgPath;
                u4 u4Var = v7Var.f71603a;
                u4Var.f71579a = str3;
                u4Var.f71580b = true;
                WxaPkgWrappingInfo wxaPkgWrappingInfo = (WxaPkgWrappingInfo) pairA.second;
                h7Var.t(wxaPkgWrappingInfo.f71036d, wxaPkgWrappingInfo.pkgVersion, v7Var);
            } else {
                z9 z9VarGa = com.tencent.mm.plugin.appbrand.app.h9.ga();
                WxaPkgWrappingInfo wxaPkgWrappingInfo2 = (WxaPkgWrappingInfo) pairA.second;
                z9VarGa.H("@LibraryAppId", wxaPkgWrappingInfo2.f71036d, wxaPkgWrappingInfo2.pkgVersion, wxaPkgWrappingInfo2.pkgPath);
            }
        }
        if (b07Var.f395222h > 0 && pInt.value > 0) {
            c7.a();
        } else if (!z18 && (z26 || z19)) {
            c7.a();
        }
        if (z18 || runnable == null) {
            return;
        }
        runnable.run();
    }

    public static void c(boolean z16) {
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_APP_BRAND_PUBLIC_LIB_UPDATE_NEXT_TIME_SEC_LONG, Long.valueOf(com.tencent.mm.sdk.platformtools.x8.i1() - 1));
        if (z16) {
            rg0.j1.u().d().i(true);
        }
    }

    public static q7 valueOf(String str) {
        s.e.a(Enum.valueOf(q7.class, str));
        return null;
    }
}
