package com.tencent.mm.plugin.appbrand;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.mm.plugin.appbrand.appcache.ModulePkgInfo;
import com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig;
import com.tencent.xwebsdk.BuildConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;

/* loaded from: classes8.dex */
public final class rc {

    /* renamed from: a */
    public final AtomicBoolean f82686a = new AtomicBoolean();

    public final void a() throws InterruptedException {
        if (this.f82686a.get()) {
            throw new InterruptedException();
        }
    }

    public final void b(List list) {
        com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(com.tencent.mm.plugin.appbrand.page.lb.f81744c.c());
        if (!r6Var.m() || !r6Var.w()) {
            r6Var.l();
            return;
        }
        com.tencent.mm.vfs.r6[] r6VarArrE = r6Var.E();
        if (r6VarArrE != null) {
            if (!(r6VarArrE.length == 0)) {
                HashMap map = new HashMap();
                for (com.tencent.mm.vfs.r6 r6Var2 : r6VarArrE) {
                    String name = r6Var2.getName();
                    kotlin.jvm.internal.o.f(name, "getName(...)");
                    String strQuote = Pattern.quote("-");
                    kotlin.jvm.internal.o.f(strQuote, "quote(...)");
                    String[] strArr = (String[]) wk5.n0.b0(name, new String[]{strQuote}, false, 0, 6, null).toArray(new String[0]);
                    if (strArr == null || strArr.length < 2) {
                        com.tencent.mm.vfs.w6.h(r6Var2.o());
                        com.tencent.mm.vfs.w6.g(r6Var2.o(), true);
                    } else {
                        String str = strArr[0];
                        if (list.contains(str)) {
                            if (kotlin.jvm.internal.o.b(BuildConfig.INSTALL_TYPE, str)) {
                                str = "@LibraryAppId";
                            }
                            int iO = com.tencent.mm.sdk.platformtools.x8.O(ym5.l.s(strArr[1], 1), 0);
                            int[] iArrO = (int[]) map.get(str);
                            if (iArrO == null) {
                                iArrO = com.tencent.mm.plugin.appbrand.appcache.y6.f71673a.g(str) ? com.tencent.mm.plugin.appbrand.appcache.h7.f71173a.o(true) : com.tencent.mm.plugin.appbrand.app.h9.ga().B(str);
                                if (iArrO == null) {
                                    iArrO = new int[]{0};
                                }
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PkgCleanupLogic", "cleanExpiredWebViewCodeCache, select_versionArray(%s), get(%s)", str, ym5.a.c(iArrO, "-1"));
                                map.put(str, iArrO);
                            }
                            if (!ym5.a.a(iArrO, iO)) {
                                com.tencent.mm.vfs.w6.h(r6Var2.o());
                                com.tencent.mm.vfs.w6.g(r6Var2.o(), true);
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PkgCleanupLogic", "cleanExpiredWebViewCodeCache, file(%s) deleted", r6Var2.o());
                            }
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PkgCleanupLogic", "cleanExpiredWebViewCodeCache, appId not include", null);
                        }
                    }
                }
                return;
            }
        }
        r6Var.l();
    }

    public final void c(List list) throws InterruptedException {
        a();
        com.tencent.mm.plugin.appbrand.appcache.lb lbVar = (com.tencent.mm.plugin.appbrand.appcache.lb) bv4.n0.c(com.tencent.mm.plugin.appbrand.appcache.lb.class);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            a();
            ((com.tencent.mm.plugin.appbrand.appcache.c4) lbVar).Ca(str);
        }
    }

    public final void d(List list) throws InterruptedException {
        a();
        LinkedList linkedList = new LinkedList();
        com.tencent.mm.plugin.appbrand.appcache.z9 z9VarGa = com.tencent.mm.plugin.appbrand.app.h9.ga();
        qc qcVar = new qc();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!kotlin.jvm.internal.o.b("@LibraryAppId", str)) {
                h21.b5 b5VarV1 = com.tencent.mm.plugin.appbrand.app.h9.Pa().v1(str, "versionInfo");
                if (b5VarV1 == null || com.tencent.mm.sdk.platformtools.x8.K0(b5VarV1.field_versionInfo)) {
                    linkedList.add(str);
                } else {
                    a();
                    if (qcVar.containsKey(str)) {
                        com.tencent.mm.plugin.appbrand.appcache.predownload.export.c1 c1Var = (com.tencent.mm.plugin.appbrand.appcache.predownload.export.c1) qcVar.get(str);
                        if (c1Var == null) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.PkgCleanupLogic", "cleanReleaseContact, pkg is null!", null);
                        } else {
                            String str2 = c1Var.f71383d;
                            int i16 = c1Var.f71384e;
                            int i17 = c1Var.f71385f;
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PkgCleanupLogic", "cleanReleaseContact, for export occupied, delete record(%s) < %d, deleting pkgCount: %d, moduleCount: %d", str2, Integer.valueOf(i17), Integer.valueOf(z9VarGa.g(str2, i16, i17)), Integer.valueOf(z9VarGa.f(str2, i16, i17)));
                        }
                    } else {
                        int i18 = b5VarV1.F0() == null ? 0 : b5VarV1.F0().f73023d;
                        int i19 = i18 + 1;
                        if (i18 > 0) {
                            int[] iArrB = z9VarGa.B(str);
                            int iG = z9VarGa.g(str, 0, i19);
                            if (iG > 0) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PkgCleanupLogic", "cleanRelease, delete record(%s) < %d, count(%d)", str, Integer.valueOf(i18), Integer.valueOf(iG));
                                if (iArrB != null) {
                                    if (!(iArrB.length == 0)) {
                                        for (int i26 : iArrB) {
                                            com.tencent.mm.vfs.w6.g(com.tencent.mm.plugin.appbrand.page.lb.f81744c.a(str, i26), true);
                                        }
                                    }
                                }
                            }
                            z9VarGa.f(str, 0, i19);
                            xc1.g gVar = (xc1.g) com.tencent.mm.plugin.appbrand.app.h9.Ma(xc1.g.class);
                            if (gVar != null) {
                                gVar.x0(str, 0, new xc1.e(i19));
                            }
                            com.tencent.mm.plugin.appbrand.appcache.nb nbVar = (com.tencent.mm.plugin.appbrand.appcache.nb) com.tencent.mm.plugin.appbrand.app.h9.Ma(com.tencent.mm.plugin.appbrand.appcache.nb.class);
                            if (nbVar != null) {
                                nbVar.x0(str, i19);
                            }
                            h21.g3 g3Var = (h21.g3) com.tencent.mm.plugin.appbrand.app.h9.Ma(h21.g3.class);
                            if (g3Var != null) {
                                g3Var.c2(str, i19);
                            }
                        }
                    }
                }
            }
        }
        if (com.tencent.mm.sdk.platformtools.x8.L0(linkedList)) {
            return;
        }
        HashSet hashSet = new HashSet(linkedList);
        com.tencent.mm.plugin.appbrand.appcache.z9 z9VarGa2 = com.tencent.mm.plugin.appbrand.app.h9.ga();
        bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.appbrand.service.i5.class);
        kotlin.jvm.internal.o.e(mVarC, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.appcache.predownload.export.WxaPkgStorageExportServiceImpl");
        List<com.tencent.mm.plugin.appbrand.appcache.predownload.export.c1> listAa = ((com.tencent.mm.plugin.appbrand.appcache.predownload.export.f1) mVarC).aa();
        if (!listAa.isEmpty()) {
            for (com.tencent.mm.plugin.appbrand.appcache.predownload.export.c1 c1Var2 : listAa) {
                String str3 = c1Var2.f71383d;
                hashSet.remove(str3);
                int i27 = c1Var2.f71384e;
                int i28 = c1Var2.f71385f;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PkgCleanupLogic", "cleanReleaseContact, for export occupied, delete record(%s) < %d, deleting pkgCount: %d, moduleCount: %d", str3, Integer.valueOf(i28), Integer.valueOf(z9VarGa2.g(str3, i27, i28)), Integer.valueOf(z9VarGa2.f(str3, i27, i28)));
            }
        }
        long millis = TimeUnit.SECONDS.toMillis(com.tencent.mm.sdk.platformtools.x8.i1() - AppBrandGlobalSystemConfig.b().N.f72830e);
        Iterator it5 = hashSet.iterator();
        while (it5.hasNext()) {
            String str4 = (String) it5.next();
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str4)) {
                kotlin.jvm.internal.o.d(str4);
                if (wk5.i0.l(str4, ModulePkgInfo.PLUGIN_CODE, false)) {
                }
            }
            if (n11.z.i().k(str4)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PkgCleanupLogic", "processReleaseWithoutContact appID(%s) is pre-download-ing, skip", str4);
            } else {
                List<com.tencent.mm.plugin.appbrand.appcache.w8> listU = z9VarGa2.u(str4, 0);
                kotlin.jvm.internal.o.f(listU, "selectAllIncludingModule\u2026By_appId_versionType(...)");
                for (com.tencent.mm.plugin.appbrand.appcache.w8 w8Var : listU) {
                    if (TextUtils.isEmpty(w8Var.field_pkgPath)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PkgCleanupLogic", "processReleaseWithoutContact, empty path, delete record(%s, %d)", w8Var.field_appId, Integer.valueOf(w8Var.field_version));
                        z9VarGa2.a(w8Var);
                    } else {
                        long jM = com.tencent.mm.vfs.w6.m(w8Var.field_pkgPath);
                        if (jM <= 0) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PkgCleanupLogic", "processReleaseWithoutContact, path not found, delete record(%s, %d)", w8Var.field_appId, Integer.valueOf(w8Var.field_version));
                            z9VarGa2.a(w8Var);
                        } else if (jM <= millis) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PkgCleanupLogic", "processReleaseWithoutContact, file expired(mtime:%d, expired_time:%d), delete record(%s, %d)", Long.valueOf(jM), Long.valueOf(millis), w8Var.field_appId, Integer.valueOf(w8Var.field_version));
                            com.tencent.mm.vfs.w6.h(w8Var.field_pkgPath);
                            z9VarGa2.a(w8Var);
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PkgCleanupLogic", "processReleaseWithoutContact, file valid(mtime:%d, expired_time:%d), keep it(%s, %d).", Long.valueOf(jM), Long.valueOf(millis), w8Var.field_appId, Integer.valueOf(w8Var.field_version));
                        }
                    }
                }
            }
        }
    }

    public final void e() {
        String strH = rg0.j1.u().h();
        kotlin.jvm.internal.o.d(strH);
        if (!wk5.i0.l(strH, "/", false)) {
            strH = strH.concat("/");
        }
        String str = strH + "appbrand/pkg/";
        com.tencent.mm.vfs.w6.v(str);
        f(str);
        String strC = com.tencent.mm.plugin.appbrand.appcache.m8.c();
        com.tencent.mm.vfs.w6.v(strC);
        kotlin.jvm.internal.o.d(strC);
        f(strC);
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(java.lang.String r11) {
        /*
            r10 = this;
            com.tencent.mm.vfs.r6 r0 = new com.tencent.mm.vfs.r6
            com.tencent.mm.vfs.z7 r11 = com.tencent.mm.vfs.z7.a(r11)
            r0.<init>(r11)
            boolean r11 = r0.m()
            if (r11 == 0) goto L8d
            boolean r11 = r0.w()
            if (r11 != 0) goto L17
            goto L8d
        L17:
            com.tencent.mm.vfs.r6[] r11 = r0.E()
            if (r11 != 0) goto L1e
            return
        L1e:
            java.lang.Class<com.tencent.mm.plugin.appbrand.appcache.w3> r0 = com.tencent.mm.plugin.appbrand.appcache.w3.class
            bv4.m r0 = bv4.n0.c(r0)
            com.tencent.mm.plugin.appbrand.appcache.w3 r0 = (com.tencent.mm.plugin.appbrand.appcache.w3) r0
            int r1 = r11.length
            r2 = 0
            r3 = r2
        L29:
            if (r3 >= r1) goto L8d
            r4 = r11[r3]
            boolean r5 = r4.x()
            java.lang.String r6 = "getAbsolutePath(...)"
            if (r5 == 0) goto L7a
            java.lang.String r5 = r4.o()
            kotlin.jvm.internal.o.f(r5, r6)
            com.tencent.mm.plugin.appbrand.appcache.z9 r7 = com.tencent.mm.plugin.appbrand.app.h9.ga()
            boolean r7 = r7.i(r5)
            com.tencent.mm.plugin.appbrand.appcache.h7 r8 = com.tencent.mm.plugin.appbrand.appcache.h7.f71173a
            boolean r9 = com.tencent.mm.plugin.appbrand.appcache.h7.f71175c
            if (r9 == 0) goto L59
            java.lang.String r9 = r4.o()
            kotlin.jvm.internal.o.f(r9, r6)
            com.tencent.mm.plugin.appbrand.appcache.WxaCommonLibRecord r6 = r8.i(r9)
            if (r6 == 0) goto L59
            r6 = 1
            goto L5a
        L59:
            r6 = r2
        L5a:
            if (r7 != 0) goto L8a
            java.lang.Class<com.tencent.mm.plugin.appbrand.v8_snapshot.e1> r7 = com.tencent.mm.plugin.appbrand.v8_snapshot.e1.class
            bv4.m r7 = bv4.n0.c(r7)
            com.tencent.mm.plugin.appbrand.v8_snapshot.e1 r7 = (com.tencent.mm.plugin.appbrand.v8_snapshot.e1) r7
            if (r7 == 0) goto L6b
            boolean r4 = r7.E6(r4)
            goto L6c
        L6b:
            r4 = r2
        L6c:
            if (r4 != 0) goto L8a
            if (r6 != 0) goto L8a
            r4 = r0
            com.tencent.mm.plugin.appbrand.appcache.y8 r4 = (com.tencent.mm.plugin.appbrand.appcache.y8) r4
            r4.da(r5)
            com.tencent.mm.plugin.appbrand.appcache.k3.b(r5)
            goto L8a
        L7a:
            boolean r5 = r4.w()
            if (r5 == 0) goto L8a
            java.lang.String r4 = r4.o()
            kotlin.jvm.internal.o.f(r4, r6)
            r10.f(r4)
        L8a:
            int r3 = r3 + 1
            goto L29
        L8d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.rc.f(java.lang.String):void");
    }

    public final void g(List list) throws InterruptedException {
        a();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            a();
            com.tencent.mm.vfs.w6.f(hb1.q.a(str));
        }
    }

    public final void h(List appIdList) {
        kotlin.jvm.internal.o.g(appIdList, "appIdList");
        if (com.tencent.mm.plugin.appbrand.app.h9.ga() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.PkgCleanupLogic", "run() entered but storage not ready", null);
            return;
        }
        if (appIdList.isEmpty()) {
            return;
        }
        this.f82686a.set(false);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            i(appIdList);
            d(appIdList);
            e();
            b(appIdList);
            c(appIdList);
            g(appIdList);
        } catch (InterruptedException e16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PkgCleanupLogic", "interrupted %s", Log.getStackTraceString(e16));
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.PkgCleanupLogic", "process occur exception %s", th6);
        } finally {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PkgCleanupLogic", "run() cost %dms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        }
    }

    public final void i(List list) {
        List listA = com.tencent.mm.plugin.appbrand.task.s0.f83978h.a().a();
        ArrayList<String> arrayList = new ArrayList(ph5.d0.q(listA, 10));
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            arrayList.add(((com.tencent.luggage.sdk.processes.s) it.next()).f29200a);
        }
        for (String str : arrayList) {
            if (list.contains(str)) {
                com.tencent.luggage.sdk.processes.r.u(com.tencent.mm.plugin.appbrand.task.s0.f83978h.a(), str, 0, false, 6, null);
            }
        }
    }
}
