package com.tencent.mm.plugin.appbrand.appcache;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.support.feature_service.ServiceDefException;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@cv4.b(dependencies = {j11.q0.class})
/* loaded from: classes8.dex */
public final class da extends bv4.w {

    /* renamed from: d */
    public final Map f71115d = new ConcurrentHashMap(4);

    /* renamed from: e */
    public final zc1.a0 f71116e = new zc1.a0();

    /* renamed from: f */
    public final m8 f71117f = new m8();

    public static void Ba(String str) {
        da daVarFa;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || (daVarFa = fa()) == null) {
            return;
        }
        ((ConcurrentHashMap) daVarFa.f71115d).remove(str);
    }

    public static boolean Ca(com.tencent.mm.vfs.r6 r6Var, long j16, String str, String str2, zc1.e0 e0Var) {
        long jA = zc1.j.a(r6Var.o());
        Long lValueOf = Long.valueOf(jA);
        boolean z16 = j16 > 0 && jA == j16;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaPkgUpdater", "[%s]verifyPkg, appId[%s] verify ok with checksumCrc32[%d]", str2, str, Long.valueOf(j16));
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaPkgUpdater", "[%s]verifyPkg, appId[%s] checksumCrc32[%d] != file.crc32[%d]", str2, str, Long.valueOf(j16), lValueOf);
        }
        if (e0Var != null) {
            e0Var.f443487a = lValueOf;
        }
        return z16;
    }

    public static boolean Fa(com.tencent.mm.vfs.r6 r6Var, String[] strArr, String str, String str2, zc1.e0 e0Var) {
        String strC = WxaPkgIntegrityChecker.c(r6Var.o());
        boolean z16 = false;
        if (strArr != null) {
            int length = strArr.length;
            int i16 = 0;
            while (true) {
                if (i16 >= length) {
                    break;
                }
                String str3 = strArr[i16];
                if (!TextUtils.isEmpty(str3) && str3.equals(strC)) {
                    z16 = true;
                    break;
                }
                i16++;
            }
        }
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaPkgUpdater", "[%s]verifyPkg, appId[%s] verify ok with checksumMd5[%s]", str2, str, strC);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaPkgUpdater", "[%s]verifyPkg, appId[%s] checksumMd5List[%s] != file.md5[%s]", str2, str, ym5.l.k(strArr, ","), strC);
        }
        if (e0Var != null) {
            e0Var.f443487a = strC;
        }
        return z16;
    }

    public static void aa(String str, String str2, k11.c cVar, fa faVar) {
        Collection<ea> collectionMa = ma(str, false);
        if (collectionMa != null) {
            for (ea eaVar : collectionMa) {
                if (eaVar != null) {
                    eaVar.c(str2, cVar, faVar);
                }
            }
        }
        Ba(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static k11.b c(java.lang.String r6, int r7, int r8, java.lang.String r9, wq4.u20 r10, com.tencent.mm.plugin.appbrand.appcache.ea r11) {
        /*
            com.tencent.mm.plugin.appbrand.appcache.da r0 = fa()
            java.lang.String r1 = "MicroMsg.WxaPkgUpdater"
            r2 = 0
            if (r0 != 0) goto Lf
            java.lang.String r6 = "startDownloadPkg, get null updater instance!!!"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r6, r2)
            return r2
        Lf:
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r6)
            if (r0 != 0) goto L4c
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r9)
            if (r0 == 0) goto L1c
            goto L4c
        L1c:
            if (r7 == 0) goto L46
            r0 = 1
            if (r7 == r0) goto L34
            r0 = 2
            if (r7 == r0) goto L34
            r0 = 6
            if (r7 == r0) goto L46
            r0 = 999(0x3e7, float:1.4E-42)
            if (r7 == r0) goto L34
            r0 = 12
            if (r7 == r0) goto L46
            r0 = 13
            if (r7 == r0) goto L46
            goto L4c
        L34:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r8 = "Unrecognized type:"
            r6.<init>(r8)
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            nh5.a.h(r6)
            throw r2
        L46:
            com.tencent.mm.plugin.appbrand.appcache.n8 r0 = new com.tencent.mm.plugin.appbrand.appcache.n8
            r0.<init>(r6, r7, r8, r9)
            goto L4d
        L4c:
            r0 = r2
        L4d:
            if (r0 != 0) goto L51
            r0 = r2
            goto L6b
        L51:
            java.lang.String r3 = "@LibraryAppId"
            r3.equals(r6)
            boolean r4 = com.tencent.mm.plugin.appbrand.appcache.h7.f71176d
            if (r4 == 0) goto L6b
            boolean r3 = r3.equalsIgnoreCase(r6)
            if (r3 == 0) goto L6b
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.SECONDS
            r4 = 300(0x12c, double:1.48E-321)
            long r3 = r3.toMillis(r4)
            int r3 = (int) r3
            r0.f179421i = r3
        L6b:
            if (r0 != 0) goto L7f
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            java.lang.Object[] r6 = new java.lang.Object[]{r6, r7, r8, r9}
            java.lang.String r7 = "startDownloadPkg, create Null request, appId %s, pkgType %d, pkgVersion %d, url %s"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r7, r6)
            return r2
        L7f:
            r0.f285566o = r10
            boolean r6 = ya(r0, r11)
            java.lang.String r7 = r0.f179413a
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r6)
            java.lang.Object[] r7 = new java.lang.Object[]{r7, r8}
            java.lang.String r8 = "startDownloadPkg, request.urlKey[%s], ret[%b]"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r8, r7)
            if (r6 == 0) goto L97
            r2 = r0
        L97:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.appcache.da.c(java.lang.String, int, int, java.lang.String, wq4.u20, com.tencent.mm.plugin.appbrand.appcache.ea):k11.b");
    }

    public static void da(k11.b bVar) {
        if (bVar == null) {
            return;
        }
        String str = bVar.f179413a;
        String str2 = bVar.f179413a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaPkgUpdater", "cancelRequest %s", str);
        try {
            da daVarFa = fa();
            if (daVarFa != null) {
                i8 i8Var = daVarFa.f71117f.f71278a;
                i8Var.getClass();
                i8Var.a(str2);
            }
        } finally {
            ma(str2, true);
            Ba(str2);
        }
    }

    public static da fa() {
        da daVar = (da) bv4.n0.c(da.class);
        try {
            daVar.requireAccountInitialized();
            if (rg0.j1.a()) {
                return daVar;
            }
            return null;
        } catch (Exception e16) {
            if ((e16 instanceof ServiceDefException) && ym5.l.b(e16.getMessage(), "logout.")) {
                return null;
            }
            throw new RuntimeException(e16);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(24:230|(2:232|(1:(1:(2:236|(1:239))(1:240))(1:241))(1:242))(1:243)|244|(3:246|(1:248)(1:249)|(24:251|(1:(2:253|(2:353|258)(2:350|257))(2:351|259))|260|(1:262)(1:263)|264|268|(1:270)|271|(2:273|(1:(2:276|(2:278|(1:280)(1:(1:282)(1:283)))(1:(1:285)(1:286)))(1:(1:288)(1:289)))(1:(1:291)(1:292)))(2:293|(1:295)(1:296))|297|(1:300)|301|(1:306)|348|307|308|(1:313)(1:312)|314|(1:316)(1:317)|318|(1:320)|321|(5:323|(1:(1:329))(1:327)|(1:331)|332|(1:334))|(2:336|337)(6:338|(1:340)|341|(1:343)(1:344)|345|346))(1:265))(1:266)|267|268|(0)|271|(0)(0)|297|(1:300)|301|(2:303|306)|348|307|308|(1:313)(0)|314|(0)(0)|318|(0)|321|(0)|(0)(0)) */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0349  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void ga(java.lang.String r42, java.lang.String r43, java.lang.String r44, int r45, int r46, java.lang.String r47, com.tencent.mm.plugin.appbrand.appcache.n5 r48) {
        /*
            Method dump skipped, instructions count: 1003
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.appcache.da.ga(java.lang.String, java.lang.String, java.lang.String, int, int, java.lang.String, com.tencent.mm.plugin.appbrand.appcache.n5):void");
    }

    public static Collection ma(String str, boolean z16) {
        da daVarFa;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || (daVarFa = fa()) == null) {
            return null;
        }
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaPkgUpdater", "removeCallbacks, key[%s]", str);
        }
        return daVarFa.f71116e.f(str);
    }

    public static boolean ya(k11.b bVar, ea eaVar) {
        da daVarFa;
        da daVarFa2;
        if (fa() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaPkgUpdater", "startDownloadPkg, get null updater instance!!!", null);
            return false;
        }
        if (bVar == null) {
            return false;
        }
        String str = bVar.f179413a;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str) && eaVar != null && (daVarFa2 = fa()) != null) {
            daVarFa2.f71116e.d(str, eaVar);
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str) && (daVarFa = fa()) != null) {
            ((ConcurrentHashMap) daVarFa.f71115d).put(str, bVar);
        }
        int iA = fa().f71117f.a(bVar);
        if (iA != 0 && iA != 2) {
            aa(str, bVar.f285563l, k11.c.ENV_ERR, null);
            return false;
        }
        if (eaVar == null) {
            return true;
        }
        eaVar.b(bVar);
        return true;
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        super.onAccountReleased(context);
        i8 i8Var = this.f71117f.f71278a;
        i8Var.f179366c.shutdownNow();
        i8Var.b();
        ((l8) i8Var.f179367d).f71255a.quit();
    }
}
