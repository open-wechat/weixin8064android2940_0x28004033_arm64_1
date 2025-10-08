package com.tencent.mm.plugin.appbrand.appusage;

import android.os.Environment;
import android.os.SystemClock;
import android.text.TextUtils;
import com.tencent.mm.autogen.mmdata.rpt.WeAppPackageDeleteActionStruct;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.appcache.b8;
import com.tencent.mm.plugin.appbrand.appcache.pa;
import com.tencent.mm.plugin.appbrand.appcache.z7;
import com.tencent.mm.plugin.appbrand.appstorage.AppBrandLocalMediaObjectManager;
import com.tencent.mm.plugin.appbrand.launching.d9;
import com.tencent.mm.plugin.appbrand.launching.e9;
import com.tencent.mm.plugin.appbrand.launching.g9;
import com.tencent.mm.plugin.appbrand.page.lb;
import com.tencent.mm.sdk.platformtools.x8;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Objects;

/* loaded from: classes8.dex */
public enum n6 {
    ;

    public static void a(String str, String str2, int i16, Runnable runnable) {
        ((rd5.t0) rd5.t0.f344539d).h(new m6(str, str2, i16, runnable), "MicroMsg.AppBrand.RemoveUsageTask");
    }

    public static void b(String str, String str2, int i16) {
        b8 b8Var = (b8) bv4.n0.c(b8.class);
        b8Var.getClass();
        z7 z7Var = new z7(b8Var, str2);
        b8Var.aa(com.tencent.mm.plugin.appbrand.jsruntime.u1.b(), z7Var);
        b8Var.aa(com.tencent.mm.plugin.appbrand.jsruntime.u1.d(), z7Var);
        ((pa) bv4.n0.c(pa.class)).getClass();
        String strH = rg0.j1.u().h();
        if (!strH.endsWith("/")) {
            strH = strH.concat("/");
        }
        com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(strH + "appbrand/loadingurl/" + str2);
        if (r6Var.m() && r6Var.w()) {
            com.tencent.mm.vfs.w6.f(r6Var.t());
        }
        String absolutePath = Environment.getExternalStorageDirectory().getAbsolutePath();
        if (!absolutePath.endsWith("/")) {
            absolutePath = absolutePath.concat("/");
        }
        com.tencent.mm.vfs.r6 r6Var2 = new com.tencent.mm.vfs.r6(absolutePath + "tencent/MicroMsg/appbrand/loadingurl");
        if (r6Var2.m() && r6Var2.w()) {
            com.tencent.mm.vfs.w6.f(r6Var2.t());
        }
        if (i16 == 0) {
            p11.b bVar = (p11.b) h9.Ma(p11.b.class);
            bVar.getClass();
            if (!(str2 == null || str2.length() == 0)) {
                bVar.f323666e.delete("AppBrandWxaPkgPreDownloadStatistics2", "appId=?", new String[]{str2});
            }
            ((h21.g3) h9.Ma(h21.g3.class)).c2(str2, Integer.MAX_VALUE);
        }
        ((com.tencent.mm.plugin.appbrand.luggage.customize.b) ((vd.a) uc.f.a(vd.a.class))).a(str2);
        h21.h2 h2Var = (h21.h2) uc.f.a(h21.h2.class);
        h21.h1.a(h2Var != null ? ((j61.k2) h2Var).a(str2) : str2);
        com.tencent.mm.sdk.platformtools.r4 r4VarA = com.tencent.mm.plugin.appbrand.app.k0.f70805a.a();
        if (r4VarA != null) {
            r4VarA.putBoolean("appbrand_enable_file_storage_space_statistics_for_".concat(str2), false);
        }
        h9.ya().x0(str2);
        e9 e9VarCa = h9.Ca();
        e9VarCa.getClass();
        if (!x8.K0(str2)) {
            g9 g9Var = new g9();
            g9Var.field_appId = str2;
            e9VarCa.delete(g9Var, false, "appId");
        }
        com.tencent.mm.sdk.platformtools.r4 r4Var = h21.s0.f258367a;
        h21.s0.f258367a.remove(str2.concat("_AppDebugEnabled"));
        com.tencent.mm.plugin.appbrand.task.checkdemo.d dVarDa = h9.da();
        dVarDa.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandTaskWxaCheckDemoInfoStorage", "delete appId(%s)", str2);
        com.tencent.mm.plugin.appbrand.task.checkdemo.c cVar = new com.tencent.mm.plugin.appbrand.task.checkdemo.c();
        cVar.field_appId = str2;
        dVarDa.delete(cVar, new String[0]);
        com.tencent.mm.plugin.appbrand.jsapi.auth.k4.J(str2);
        String uin = rj.v.a(((s11.e) bv4.n0.c(s11.e.class)).t3(str2));
        try {
            com.tencent.mm.plugin.appbrand.jsapi.file.f2.h(uin, str2).cleanupDirectory();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.RemoveUsageTask", "clean NonFlatten appId=%s e=%s", str2, e16);
        }
        try {
            com.tencent.mm.plugin.appbrand.jsapi.file.f2.i(uin, str2).cleanupDirectory();
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.RemoveUsageTask", "clean OpenDataNonFlatten appId=%s e=%s", str2, e17);
        }
        try {
            com.tencent.mm.plugin.appbrand.jsapi.file.f2.j(uin, str2).cleanupDirectory();
        } catch (Exception e18) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.RemoveUsageTask", "clean PrivateNonFlatten appId=%s e=%s", str2, e18);
        }
        try {
            com.tencent.mm.plugin.appbrand.jsapi.file.f2.c(uin, str2).cleanupDirectory();
        } catch (Exception e19) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.RemoveUsageTask", "clean ClientDataFlatten appId=%s e=%s", str2, e19);
        }
        try {
            com.tencent.mm.plugin.appbrand.jsapi.file.f2.k(uin, str2).cleanupDirectory();
        } catch (Exception e26) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.RemoveUsageTask", "clean SinglePageNotFlatten appId=%s e=%s", str2, e26);
        }
        try {
            String str3 = com.tencent.mm.plugin.appbrand.jsapi.file.f2.e() + str2 + "/blobTmp/";
            com.tencent.mm.vfs.r6 r6Var3 = new com.tencent.mm.vfs.r6(str3);
            com.tencent.mm.vfs.w6.g(str3, true);
            if (r6Var3.m()) {
                r6Var3.l();
            }
        } catch (Exception e27) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.RemoveUsageTask", "clean flattenBlobPath appId=%s e=%s", str2, e27);
        }
        Collection collection = AppBrandLocalMediaObjectManager.f71707a;
        if (!x8.K0(str2)) {
            com.tencent.mm.vfs.w6.f(AppBrandLocalMediaObjectManager.f(str2));
        }
        com.tencent.mm.plugin.appbrand.appstorage.j0 j0Var = com.tencent.mm.plugin.appbrand.appstorage.j0.f71838a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandStorageQuotaManager", "clearCalculatedStorageSize ".concat(str2), null);
        com.tencent.mm.plugin.appbrand.app.k0 k0Var = com.tencent.mm.plugin.appbrand.app.k0.f70805a;
        com.tencent.mm.sdk.platformtools.r4 r4VarB = k0Var.b("AppBrandStorageQuota");
        if (r4VarB != null) {
            r4VarB.remove("storage_size_" + str2 + "_temp");
        }
        com.tencent.mm.sdk.platformtools.r4 r4VarB2 = k0Var.b("AppBrandStorageQuota");
        if (r4VarB2 != null) {
            r4VarB2.remove("storage_size_" + str2 + "_saved_temp");
        }
        com.tencent.mm.sdk.platformtools.r4 r4VarB3 = k0Var.b("AppBrandStorageQuota");
        if (r4VarB3 != null) {
            r4VarB3.remove("storage_size_" + str2 + "_normal_none_flatten");
        }
        if (com.tencent.mm.plugin.appbrand.appcache.g0.a(i16)) {
            ((com.tencent.mm.plugin.appbrand.launching.a5) h9.Ma(com.tencent.mm.plugin.appbrand.launching.a5.class)).G0(str2, i16, "{}");
            ((com.tencent.mm.plugin.appbrand.appcache.o) h9.Ma(com.tencent.mm.plugin.appbrand.appcache.o.class)).x0(str2, i16);
        }
        com.tencent.mm.vfs.r6 r6Var4 = new com.tencent.mm.vfs.r6(lb.f81744c.c());
        if (r6Var4.m() && r6Var4.w()) {
            com.tencent.mm.vfs.r6[] r6VarArrE = r6Var4.E();
            if (r6VarArrE == null) {
                r6VarArrE = new com.tencent.mm.vfs.r6[0];
            }
            for (com.tencent.mm.vfs.r6 r6Var5 : r6VarArrE) {
                if (r6Var5.getName().startsWith(str2)) {
                    if (r6Var5.x()) {
                        r6Var5.l();
                    } else {
                        com.tencent.mm.vfs.w6.g(r6Var5.o(), true);
                    }
                }
            }
        }
        hb1.g.a(str2, i16);
        Iterable iterableT = com.tencent.mm.vfs.w6.t(com.tencent.mm.plugin.appbrand.jsruntime.d2.a(), false);
        if (iterableT != null) {
            Iterator it = iterableT.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                com.tencent.mm.vfs.x1 x1Var = (com.tencent.mm.vfs.x1) it.next();
                if (x1Var.f199922f) {
                    String str4 = x1Var.f199918b;
                    if (kotlin.jvm.internal.o.b(str2, str4)) {
                        if (!com.tencent.mm.vfs.w6.g(com.tencent.mm.plugin.appbrand.jsruntime.d2.a() + '/' + str4, true)) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.V8WasmCacheCleanupLogic", "wasm cache %s remove failed.", str2);
                        }
                    }
                }
            }
        }
        Iterable iterableT2 = com.tencent.mm.vfs.w6.t(com.tencent.mm.plugin.appbrand.jsruntime.l1.a(), false);
        if (iterableT2 != null) {
            Iterator it5 = iterableT2.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                com.tencent.mm.vfs.x1 x1Var2 = (com.tencent.mm.vfs.x1) it5.next();
                if (x1Var2.f199922f) {
                    String str5 = x1Var2.f199918b;
                    if (kotlin.jvm.internal.o.b(str2, str5)) {
                        if (!com.tencent.mm.vfs.w6.g(com.tencent.mm.plugin.appbrand.jsruntime.l1.a() + '/' + str5, true)) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.MBShaderCacheCleanupLogic", "shader cache %s remove failed.", str2);
                        }
                    }
                }
            }
        }
        com.tencent.mm.plugin.appbrand.appcache.l lVar = (com.tencent.mm.plugin.appbrand.appcache.l) h9.Ma(com.tencent.mm.plugin.appbrand.appcache.l.class);
        lVar.getClass();
        if (!(str2.length() == 0)) {
            lVar.f71248e.delete(lVar.getTableName(), "appId=?", new String[]{str2});
        }
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        try {
            keyStore.load(null);
            String str6 = "com.tencent.mm.plugin.appbrand.jsapi.crypto." + str2 + ".key.";
            Enumeration<String> enumerationAliases = keyStore.aliases();
            kotlin.jvm.internal.o.f(enumerationAliases, "aliases(...)");
            while (enumerationAliases.hasMoreElements()) {
                String strNextElement = enumerationAliases.nextElement();
                kotlin.jvm.internal.o.d(strNextElement);
                if (wk5.i0.w(strNextElement, str6, false)) {
                    try {
                        keyStore.deleteEntry(strNextElement);
                    } catch (KeyStoreException e28) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrand.JsApiCrypto", e28, "Cannot remove key with alias ".concat(strNextElement), new Object[0]);
                    }
                }
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrand.JsApiCrypto", th6, "keyStore load fail", new Object[0]);
        }
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String strA = com.tencent.mm.plugin.appbrand.jsruntime.u1.a();
        kotlin.jvm.internal.o.f(strA, "retrieve(...)");
        com.tencent.mm.plugin.appbrand.jsruntime.r1.c(str2, strA);
        String strC = com.tencent.mm.plugin.appbrand.jsruntime.u1.c();
        kotlin.jvm.internal.o.f(strC, "retrieveSnapshot(...)");
        com.tencent.mm.plugin.appbrand.jsruntime.r1.c(str2, strC);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.V8CodeCacheCleanupLogic", "deleteUsrCacheByAppId(" + str2 + ") cost:" + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms", null);
        ((com.tencent.mm.plugin.appbrand.appcache.c4) ((com.tencent.mm.plugin.appbrand.appcache.lb) bv4.n0.c(com.tencent.mm.plugin.appbrand.appcache.lb.class))).Ca(str2);
        ((i11.a) ((h11.k) bv4.n0.c(h11.k.class))).aa(str2);
        kotlin.jvm.internal.o.g(uin, "uin");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandWxAudioCache", "[clear] result" + com.tencent.mm.vfs.w6.g(new ae.a(uin, str2).f2570d, true), null);
        com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.u uVar = com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.u.f73532a;
        p21.a aVar = p21.a.f323746a;
        aVar.a("MicroMsg.AppBrandMonitoredBluetoothDeviceService", "deleteAppInfoAsync, appId: " + str2 + ", versionType: " + i16);
        if (com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.u.f73533b) {
            ((rd5.t0) rd5.t0.f344539d).q(new com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.h(str2, i16), "MicroMsg.AppBrandMonitoredBluetoothDeviceService");
        } else {
            aVar.b("MicroMsg.AppBrandMonitoredBluetoothDeviceService", "deleteAppInfoAsync, not in main process");
        }
        com.tencent.mm.plugin.appbrand.appcache.l3.f71249a.m();
        h21.m2 m2Var = h21.m2.f258245a;
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.RequirePrivateInfoLogic", "clearExtFlag %s", str2);
        com.tencent.mm.sdk.platformtools.r4 r4Var2 = (com.tencent.mm.sdk.platformtools.r4) ((oh5.n) h21.m2.f258246b).getValue();
        String str7 = String.format(h21.m2.f258247c, Arrays.copyOf(new Object[]{str2}, 1));
        kotlin.jvm.internal.o.f(str7, "format(...)");
        r4Var2.remove(str7);
        qe.q.f335827a.a().remove(str2);
        com.tencent.mm.plugin.appbrand.appcache.predownload.u0 u0VarAa = com.tencent.mm.plugin.appbrand.appcache.predownload.u0.aa();
        if (u0VarAa != null) {
            u0VarAa.fa(str2);
        }
    }

    public static void c(String str, String str2, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.RemoveUsageTask", "removeImpl with username(%s) appId(%s) type(%d)", str, str2, Integer.valueOf(i16));
        if (x8.K0(str)) {
            return;
        }
        h9.Na().d1(str, i16);
        ((d1) h9.Ma(d1.class)).G0(str);
        ((com.tencent.mm.plugin.appbrand.backgroundfetch.b0) h9.Ma(com.tencent.mm.plugin.appbrand.backgroundfetch.b0.class)).e(str);
        String strD = TextUtils.isEmpty(str2) ? h21.q3.d(str) : str2;
        if (TextUtils.isEmpty(strD)) {
            return;
        }
        Objects.requireNonNull(strD);
        yy0.k0 k0VarSa = h9.sa();
        if (k0VarSa != null) {
            try {
                k0VarSa.i("AppBrandWxaPkgManifestRecord", "delete from AppBrandWxaPkgManifestRecord where debugType=0 and version=0");
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MiroMsg.WxaPkgStorageInvalidRecordFixer", e16, " removeInvalidReleaseRecords", new Object[0]);
            }
        }
        com.tencent.mm.plugin.appbrand.task.s0.f83978h.a().M(new com.tencent.mm.plugin.appbrand.magicbrush_frame.appbrand_host.f(strD, i16));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.RemoveUsageTask", "miniprogram(%s %d) before kill", strD, Integer.valueOf(i16));
        com.tencent.mm.plugin.appbrand.task.s0.B().t(strD, i16, true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.RemoveUsageTask", "miniprogram(%s %d) killed", strD, Integer.valueOf(i16));
        int iD = h9.ga().d(strD, i16);
        WeAppPackageDeleteActionStruct weAppPackageDeleteActionStruct = new WeAppPackageDeleteActionStruct();
        weAppPackageDeleteActionStruct.f59423d = 1L;
        weAppPackageDeleteActionStruct.f59424e = weAppPackageDeleteActionStruct.b("Appid", strD, true);
        weAppPackageDeleteActionStruct.f59425f = i16;
        weAppPackageDeleteActionStruct.f59426g = iD;
        weAppPackageDeleteActionStruct.f59427h = 1L;
        weAppPackageDeleteActionStruct.k();
        boolean zQ = h9.ga().q(strD, 0);
        boolean zQ2 = h9.ga().q(strD, 2);
        boolean zQ3 = h9.ga().q(strD, 1);
        boolean zG0 = ((w2) h9.Ma(w2.class)).G0(str, i16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.RemoveUsageTask", "removeImpl, with username(%s) appId(%s) type(%d) hasRelease(%B), hasPreview(%B), hasDebug(%B), isCollection(%B)", str, strD, Integer.valueOf(i16), Boolean.valueOf(zQ), Boolean.valueOf(zQ2), Boolean.valueOf(zQ3), Boolean.valueOf(zG0));
        if (zQ || zQ2 || zQ3) {
            ((xc1.g) h9.Ma(xc1.g.class)).x0(strD, i16, xc1.d.f422324a);
            if (!zQ) {
                ((h21.g3) h9.Ma(h21.g3.class)).S0(str, false);
            }
        } else {
            h21.b5 b5VarG1 = h9.Pa().G1(str, "smallHeadURL", "bigHeadURL", "brandIconURL", "roundedSquareIconURL");
            if (b5VarG1 != null) {
                String[] strArr = {b5VarG1.field_smallHeadURL, b5VarG1.field_bigHeadURL, b5VarG1.field_brandIconURL, b5VarG1.field_roundedSquareIconURL};
                for (int i17 = 0; i17 < 4; i17++) {
                    String str3 = strArr[i17];
                    wt0.b bVar = wt0.d0.f417016a;
                    bVar.getClass();
                    if (!x8.K0(str3)) {
                        String strJ = wt0.b.j(str3);
                        if (!bVar.f416997d.d(strJ)) {
                            ((wt0.k) bVar.f416999f).a(strJ);
                        }
                    }
                    if (!x8.K0(str3)) {
                        wt0.n nVar = (wt0.n) bVar.f416998e;
                        nVar.getClass();
                        if (x8.K0(str3)) {
                            continue;
                        } else {
                            synchronized (nVar.f417036a) {
                                Iterator it = ((com.tencent.mm.sdk.platformtools.u2) nVar.f417036a).keySet().iterator();
                                while (it.hasNext()) {
                                    if (((String) it.next()).contains(str3)) {
                                        it.remove();
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if (zG0) {
                h21.q3.h(str);
            } else {
                h9.Pa().S0(str, false);
            }
            xc1.g gVar = (xc1.g) h9.Ma(xc1.g.class);
            gVar.getClass();
            gVar.x0(strD, -1, xc1.d.f422324a);
            ((h21.g3) h9.Ma(h21.g3.class)).S0(str, false);
            h21.d3 d3Var = (h21.d3) h9.Ma(h21.d3.class);
            d3Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("Luggage.WeDataExptInfoStorage", "deleteExptInfo(appId:" + strD + ')', null);
            if (!(strD.length() == 0)) {
                d3Var.f258145d.delete(d3Var.getTableName(), "appId=?", new String[]{strD});
            }
        }
        d9.g(str, strD);
        d9.c(str, strD);
        ((q11.s) h9.Ma(q11.s.class)).c(strD);
        ((q11.s) h9.Ma(q11.s.class)).d(str);
        b(str, strD, i16);
    }

    public static n6 valueOf(String str) {
        s.e.a(Enum.valueOf(n6.class, str));
        return null;
    }
}
