package com.tencent.mm.plugin.appbrand.appcache;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionModuleInfo;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaWidgetInfo;
import com.tencent.mm.pointers.PInt;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import wq4.b07;

/* loaded from: classes8.dex */
public final class z9 implements h0, b4 {

    /* renamed from: f */
    public static final String[] f71693f = {ht4.l0.getCreateSQLs(w8.f71628J, "AppBrandWxaPkgManifestRecord")};

    /* renamed from: g */
    public static volatile boolean f71694g = false;

    /* renamed from: h */
    public static volatile Runnable f71695h;

    /* renamed from: d */
    public final ht4.i0 f71696d;

    /* renamed from: e */
    public final y9 f71697e;

    public z9(ht4.i0 i0Var) {
        this.f71696d = i0Var;
        this.f71697e = new y9(i0Var);
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.b4
    /* renamed from: A */
    public w8 W(String str, int i16, String... strArr) {
        String str2;
        String[] strArr2;
        String str3;
        w8 w8Var = null;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return null;
        }
        h(str);
        if (g0.b(i16)) {
            str2 = String.format(Locale.US, "%s=? and %s=?", "appId", "debugType");
            strArr2 = new String[]{str, String.valueOf(i16)};
            str3 = "version desc";
        } else {
            if (!g0.a(i16)) {
                throw new RuntimeException("Illegal pkgType " + i16);
            }
            str2 = String.format(Locale.US, "%s=? and %s=? and %s=?", "appId", "debugType", ProviderConstants.API_COLNAME_FEATURE_VERSION);
            strArr2 = new String[]{str, String.valueOf(i16), "1"};
            str3 = "createTime desc";
        }
        Cursor cursorL = this.f71696d.l("AppBrandWxaPkgManifestRecord", com.tencent.mm.sdk.platformtools.x8.N0(strArr) ? null : strArr, str2, strArr2, null, null, str3);
        if (cursorL == null) {
            return null;
        }
        if (cursorL.moveToFirst()) {
            w8Var = new w8();
            w8Var.convertFrom(cursorL);
            w8Var.field_appId = str;
            w8Var.field_debugType = i16;
        }
        cursorL.close();
        return w8Var;
    }

    public int[] B(String str) {
        h(str);
        return D(str, 0);
    }

    public int[] D(String str, int i16) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return null;
        }
        if (!g0.b(i16)) {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            return null;
        }
        List listZ = z(str, i16, x9.DESC, ProviderConstants.API_COLNAME_FEATURE_VERSION);
        if (com.tencent.mm.sdk.platformtools.x8.L0(listZ)) {
            return null;
        }
        int[] iArr = new int[listZ.size()];
        Iterator it = listZ.iterator();
        int i17 = 0;
        while (it.hasNext()) {
            iArr[i17] = ((w8) it.next()).field_version;
            i17++;
        }
        return iArr;
    }

    public boolean E(w8 w8Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandWxaPkgStorage", "updateManifest, appId %s, version %d, pkgType %d", w8Var.field_appId, Integer.valueOf(w8Var.field_version), Integer.valueOf(w8Var.field_debugType));
        if (TextUtils.isEmpty(w8Var.field_appId)) {
            return false;
        }
        h(w8Var.field_appId);
        if (g0.a(w8Var.field_debugType)) {
            w8Var.field_version = 1;
        }
        boolean zUpdateNotify = this.f71697e.updateNotify(w8Var, true, w8.I);
        if (zUpdateNotify && com.tencent.mm.vfs.w6.k(w8Var.field_pkgPath)) {
            ((y8) ((w3) bv4.n0.c(w3.class))).aa(w8Var.field_pkgPath);
        }
        return zUpdateNotify;
    }

    public boolean F(String str, int i16, int i17, List list) {
        String string;
        String str2;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || com.tencent.mm.sdk.platformtools.x8.L0(list)) {
            return false;
        }
        h(str);
        int i18 = !g0.b(i16) ? 1 : i17;
        StringBuilder sb6 = new StringBuilder("{");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            WxaAttributes$WxaVersionModuleInfo wxaAttributes$WxaVersionModuleInfo = (WxaAttributes$WxaVersionModuleInfo) it.next();
            sb6.append(',');
            sb6.append(wxaAttributes$WxaVersionModuleInfo.f73043d);
            sb6.append("::");
            sb6.append(wxaAttributes$WxaVersionModuleInfo.f73044e);
        }
        sb6.append('}');
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandWxaPkgStorage", "updateModuleList, appId %s, type %d, version %d, list %s", str, Integer.valueOf(i16), Integer.valueOf(i18), sb6.toString());
        Iterator it5 = list.iterator();
        while (it5.hasNext()) {
            WxaAttributes$WxaVersionModuleInfo wxaAttributes$WxaVersionModuleInfo2 = (WxaAttributes$WxaVersionModuleInfo) it5.next();
            String strA = m5.a(wxaAttributes$WxaVersionModuleInfo2.f73043d);
            if (com.tencent.mm.sdk.platformtools.x8.K0(null)) {
                StringBuilder sb7 = new StringBuilder();
                sb7.append(str);
                if (com.tencent.mm.sdk.platformtools.x8.K0(strA)) {
                    str2 = "";
                } else {
                    str2 = "$" + strA;
                }
                sb7.append(str2);
                string = sb7.toString();
            } else {
                string = null;
            }
            if (g0.b(i16)) {
                l(string, i16, i18, wxaAttributes$WxaVersionModuleInfo2.f73044e, null);
            } else {
                k(string, i16, null, wxaAttributes$WxaVersionModuleInfo2.f73044e, 0L, 0L);
            }
            String str3 = wxaAttributes$WxaVersionModuleInfo2.f73049m;
            if (!com.tencent.mm.sdk.platformtools.x8.K0(wxaAttributes$WxaVersionModuleInfo2.f73043d) && !com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
                I(str, wxaAttributes$WxaVersionModuleInfo2.f73043d, i18, i16, str3, 13);
            }
            G(str, i18, i16, wxaAttributes$WxaVersionModuleInfo2.f73043d, wxaAttributes$WxaVersionModuleInfo2.f73050n);
        }
        return true;
    }

    public void G(String str, int i16, int i17, String str2, List list) {
        String strA;
        h(str);
        if (list == null || list.size() <= 0) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            WxaAttributes$WxaWidgetInfo wxaAttributes$WxaWidgetInfo = (WxaAttributes$WxaWidgetInfo) it.next();
            int i18 = wxaAttributes$WxaWidgetInfo.f73053d;
            String str3 = wxaAttributes$WxaWidgetInfo.f73054e;
            String str4 = "";
            if (i18 == 0) {
                strA = "";
            } else if (i18 == 6) {
                strA = ModulePkgInfo.PLUGIN_CODE;
            } else if (i18 == 12) {
                strA = ModulePkgInfo.MODULE_WITHOUT_PLUGIN_CODE;
            } else if (i18 == 13) {
                strA = m5.a(str2) + "$__WITHOUT_PLUGINCODE__";
            } else if (i18 == 22) {
                strA = ModulePkgInfo.MODULE_WITHOUT_MULTI_PLUGIN_CODE;
            } else if (i18 != 23) {
                strA = m5.a(str2);
            } else {
                strA = m5.a(str2) + "$__WITHOUT_MULTI_PLUGINCODE__";
            }
            String string = null;
            if (com.tencent.mm.sdk.platformtools.x8.K0(null)) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(str);
                if (!com.tencent.mm.sdk.platformtools.x8.K0(strA)) {
                    str4 = "$" + strA;
                }
                sb6.append(str4);
                string = sb6.toString();
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandWxaPkgStorage", "multiPkg updatePkgInfoList pkgInfoKey:%s,pkgType:%d,codeType:%d", string, Integer.valueOf(i18), Integer.valueOf(i17));
            if (i17 == 0) {
                l(string, i17, i16, str3, null);
            } else {
                k(string, i17, "", str3, 0L, 0L);
            }
        }
    }

    public boolean H(String str, int i16, int i17, String str2) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return false;
        }
        h(str);
        if (g0.a(i16)) {
            i17 = 1;
        }
        ContentValues contentValues = new ContentValues(1);
        contentValues.put("pkgPath", str2);
        boolean z16 = this.f71696d.e("AppBrandWxaPkgManifestRecord", contentValues, String.format("%s=? and %s=? and %s=?", "appId", "debugType", ProviderConstants.API_COLNAME_FEATURE_VERSION), new String[]{str, String.valueOf(i16), String.valueOf(i17)}) > 0;
        if (z16) {
            ((y8) ((w3) bv4.n0.c(w3.class))).aa(str2);
        }
        return z16;
    }

    public void I(String str, String str2, int i16, int i17, String str3, int i18) {
        String strA;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandWxaPkgStorage", "updateWithoutPluginCodeInfo withoutLibMd5 null appid:%s,modulename:%s!", str, str2);
            return;
        }
        String str4 = "";
        if (i18 == 0) {
            strA = "";
        } else if (i18 == 6) {
            strA = ModulePkgInfo.PLUGIN_CODE;
        } else if (i18 == 12) {
            strA = ModulePkgInfo.MODULE_WITHOUT_PLUGIN_CODE;
        } else if (i18 == 13) {
            strA = m5.a(str2) + "$__WITHOUT_PLUGINCODE__";
        } else if (i18 == 22) {
            strA = ModulePkgInfo.MODULE_WITHOUT_MULTI_PLUGIN_CODE;
        } else if (i18 != 23) {
            strA = m5.a(str2);
        } else {
            strA = m5.a(str2) + "$__WITHOUT_MULTI_PLUGINCODE__";
        }
        String string = null;
        if (com.tencent.mm.sdk.platformtools.x8.K0(null)) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(str);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(strA)) {
                str4 = "$" + strA;
            }
            sb6.append(str4);
            string = sb6.toString();
        }
        String str5 = string;
        if (i17 == 0) {
            l(str5, i17, i16, str3, null);
        } else {
            k(str5, i17, "", str3, 0L, 0L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(com.tencent.mm.plugin.appbrand.appcache.w8 r4) {
        /*
            r3 = this;
            java.lang.String r0 = r4.field_appId
            r3.h(r0)
            java.lang.String r0 = r4.field_appId
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r0 != 0) goto L19
            java.lang.String[] r0 = com.tencent.mm.plugin.appbrand.appcache.w8.I
            com.tencent.mm.plugin.appbrand.appcache.y9 r1 = r3.f71697e
            boolean r0 = r1.delete(r4, r0)
            if (r0 == 0) goto L19
            r0 = 1
            goto L1a
        L19:
            r0 = 0
        L1a:
            if (r0 == 0) goto L34
            java.lang.Class<com.tencent.mm.plugin.appbrand.appcache.w3> r1 = com.tencent.mm.plugin.appbrand.appcache.w3.class
            bv4.m r1 = bv4.n0.c(r1)
            com.tencent.mm.plugin.appbrand.appcache.w3 r1 = (com.tencent.mm.plugin.appbrand.appcache.w3) r1
            java.lang.String r2 = r4.field_pkgPath
            com.tencent.mm.plugin.appbrand.appcache.y8 r1 = (com.tencent.mm.plugin.appbrand.appcache.y8) r1
            r1.fa(r2)
            java.lang.String r1 = r4.field_appId
            int r2 = r4.field_debugType
            int r4 = r4.field_version
            r3.e(r1, r2, r4)
        L34:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.appcache.z9.a(com.tencent.mm.plugin.appbrand.appcache.w8):boolean");
    }

    public boolean b() {
        Locale locale = Locale.ENGLISH;
        String str = String.format(locale, "%s != ?", "appId");
        String[] strArr = {"@LibraryAppId"};
        String str2 = String.format(locale, "select %s from %s where %s", "pkgPath", p(), str);
        ht4.i0 i0Var = this.f71696d;
        Cursor cursorA = i0Var.a(str2, strArr, 2);
        if (cursorA != null) {
            try {
                if (cursorA.moveToFirst()) {
                    do {
                        String string = cursorA.getString(0);
                        if (com.tencent.mm.vfs.w6.h(string)) {
                            ((y8) ((w3) bv4.n0.c(w3.class))).fa(string);
                        }
                    } while (cursorA.moveToNext());
                }
            } catch (Throwable th6) {
                if (cursorA != null) {
                    try {
                        cursorA.close();
                    } catch (Throwable th7) {
                        th6.addSuppressed(th7);
                    }
                }
                throw th6;
            }
        }
        if (cursorA != null) {
            cursorA.close();
        }
        return i0Var.delete(p(), str, strArr) > 0;
    }

    public boolean c() {
        Locale locale = Locale.ENGLISH;
        String str = String.format(locale, "%s like ?", "appId");
        String[] strArr = {"%$__PLUGINCODE__"};
        String str2 = String.format(locale, "select %s from %s where %s", "pkgPath", p(), str);
        ht4.i0 i0Var = this.f71696d;
        Cursor cursorA = i0Var.a(str2, strArr, 2);
        if (cursorA != null) {
            try {
                if (cursorA.moveToFirst()) {
                    do {
                        String string = cursorA.getString(0);
                        if (com.tencent.mm.vfs.w6.h(string)) {
                            ((y8) ((w3) bv4.n0.c(w3.class))).fa(string);
                        }
                    } while (cursorA.moveToNext());
                }
            } catch (Throwable th6) {
                if (cursorA != null) {
                    try {
                        cursorA.close();
                    } catch (Throwable th7) {
                        th6.addSuppressed(th7);
                    }
                }
                throw th6;
            }
        }
        if (cursorA != null) {
            cursorA.close();
        }
        return i0Var.delete(p(), str, strArr) > 0;
    }

    public int d(String str, int i16) {
        int i17 = 0;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return 0;
        }
        h(str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandWxaPkgStorage", "deleteAppPkg, appId %s, debugType %d", str, Integer.valueOf(i16));
        String strA = ca.a(str, i16);
        Cursor cursorK = this.f71696d.k("AppBrandWxaPkgManifestRecord", new String[]{"pkgPath"}, strA, null, null, null, null, 2);
        if (cursorK != null) {
            try {
                if (cursorK.moveToFirst()) {
                    String string = cursorK.getString(0);
                    if (com.tencent.mm.vfs.w6.h(string)) {
                        ((y8) ((w3) bv4.n0.c(w3.class))).fa(string);
                        i17 = 1;
                    }
                }
            } catch (Throwable th6) {
                if (cursorK != null) {
                    try {
                        cursorK.close();
                    } catch (Throwable th7) {
                        th6.addSuppressed(th7);
                    }
                }
                throw th6;
            }
        }
        if (cursorK != null) {
            cursorK.close();
        }
        this.f71696d.delete("AppBrandWxaPkgManifestRecord", strA, null);
        return i17 + e(str, i16, -1);
    }

    public int e(String str, int i16, int i17) {
        String str2;
        ht4.i0 i0Var = this.f71696d;
        h(str);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(ca.b(str, i16));
        sb6.append(" and ");
        if (i17 > 0) {
            str2 = "version=" + i17;
        } else {
            str2 = "1=1";
        }
        sb6.append(str2);
        String string = sb6.toString();
        int i18 = 0;
        try {
            Cursor cursorA = i0Var.a(String.format(Locale.ENGLISH, "select %s from %s where %s", "pkgPath", p(), string), null, 2);
            if (cursorA != null) {
                try {
                    if (cursorA.moveToFirst()) {
                        int i19 = 0;
                        do {
                            try {
                                String string2 = cursorA.getString(0);
                                if (com.tencent.mm.vfs.w6.h(string2)) {
                                    ((y8) ((w3) bv4.n0.c(w3.class))).fa(string2);
                                    i19++;
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                i18 = i19;
                                if (cursorA != null) {
                                    try {
                                        cursorA.close();
                                    } catch (Throwable th7) {
                                        th.addSuppressed(th7);
                                    }
                                }
                                throw th;
                            }
                        } while (cursorA.moveToNext());
                        i18 = i19;
                    }
                } catch (Throwable th8) {
                    th = th8;
                }
            }
            if (cursorA != null) {
                cursorA.close();
            }
            if (i18 > 0) {
                i0Var.delete(p(), string, null);
            }
            return i18;
        } finally {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandWxaPkgStorage", "deleteModuleList, appId %s, type %d, version %d, return count %d", str, Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
        }
    }

    public int f(String str, int i16, int i17) {
        h(str);
        if (!g0.b(i16)) {
            return 0;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandWxaPkgStorage", "deleteModuleListBelowVersion appId[%s] versionType[%d] pkgVersion[%d]", str, Integer.valueOf(i16), Integer.valueOf(i17));
        return this.f71696d.delete("AppBrandWxaPkgManifestRecord", ca.b(str, i16) + " and version<" + i17, null);
    }

    public int g(String str, int i16, int i17) {
        h(str);
        if (!g0.b(i16)) {
            return 0;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandWxaPkgStorage", "deletePkgsBelowVersion, appId %s, versionType %d, pkgVersion %d", str, Integer.valueOf(i16), Integer.valueOf(i17));
        return this.f71696d.delete("AppBrandWxaPkgManifestRecord", ca.a(str, i16) + " and version<" + i17, null);
    }

    public void h(String str) {
        if (f71694g && "@LibraryAppId".equals(str) && f71695h != null) {
            f71695h.run();
        }
    }

    public boolean i(String str) {
        Cursor cursorK = this.f71696d.k("AppBrandWxaPkgManifestRecord", new String[]{"appId"}, String.format("%s=?", "pkgPath"), new String[]{str}, null, null, null, 2);
        if (cursorK == null) {
            return false;
        }
        boolean zMoveToFirst = cursorK.moveToFirst();
        cursorK.close();
        return zMoveToFirst;
    }

    public boolean j(b07 b07Var, PInt pInt) {
        if (b07Var.f395220f < 0 || com.tencent.mm.sdk.platformtools.x8.K0(b07Var.f395218d) || com.tencent.mm.sdk.platformtools.x8.K0(b07Var.f395219e)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandWxaPkgStorage", "flushLibPkgVersionInfo, invalid resp: version( %d ), url( %s ), md5( %s )", Integer.valueOf(b07Var.f395220f), b07Var.f395218d, b07Var.f395219e);
            return false;
        }
        h("@LibraryAppId");
        if (b07Var.f395222h > 0) {
            int iDelete = this.f71696d.delete("AppBrandWxaPkgManifestRecord", String.format("%s=? and %s=? and %s>?", "appId", "debugType", ProviderConstants.API_COLNAME_FEATURE_VERSION), new String[]{"@LibraryAppId", String.valueOf(0), String.valueOf(b07Var.f395220f)});
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandWxaPkgStorage", "flushLibPkgVersionInfo, delete manifest.version > %d, ret = %d", Integer.valueOf(b07Var.f395220f), Integer.valueOf(iDelete));
            if (pInt != null) {
                pInt.value = iDelete;
            }
        }
        return l("@LibraryAppId", 0, b07Var.f395220f, b07Var.f395219e, b07Var.f395218d);
    }

    public boolean k(String str, int i16, String str2, String str3, long j16, long j17) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandWxaPkgStorage", "flushWxaDebugAppVersionInfo, null or nil appId", null);
            return false;
        }
        h(str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandWxaPkgStorage", "flushWxaDebugAppVersionInfo, appId %s, type %d, url %s, md5 %s, lifespan[%d, %d]", str, Integer.valueOf(i16), str2, str3, Long.valueOf(j16), Long.valueOf(j17));
        String str4 = i16 == 999 ? "@LibraryAppId" : str;
        w8 w8VarC = C(str4, 1, i16, new String[0]);
        if (w8VarC == null) {
            w8 w8Var = new w8();
            w8Var.field_appId = str4;
            w8Var.field_version = 1;
            w8Var.field_debugType = i16;
            w8Var.field_downloadURL = str2;
            w8Var.field_versionMd5 = str3;
            w8Var.field_startTime = j16;
            w8Var.field_endTime = j17;
            w8Var.field_createTime = com.tencent.mm.sdk.platformtools.x8.i1();
            r(w8Var);
            return true;
        }
        boolean z16 = (com.tencent.mm.sdk.platformtools.x8.K0(str3) || com.tencent.mm.sdk.platformtools.x8.K0(w8VarC.field_versionMd5) || str3.equals(w8VarC.field_versionMd5)) ? false : true;
        String str5 = str2 == null ? "" : str2;
        String str6 = w8VarC.field_downloadURL;
        boolean z17 = !str5.equals(str6 != null ? str6 : "");
        if (!z16) {
            if (z17) {
                w8VarC.field_downloadURL = str2;
                w8VarC.field_startTime = j16;
                w8VarC.field_endTime = j17;
                E(w8VarC);
            }
            return false;
        }
        w8VarC.field_downloadURL = str2;
        if (com.tencent.mm.vfs.w6.h(w8VarC.field_pkgPath)) {
            ((y8) ((w3) bv4.n0.c(w3.class))).fa(w8VarC.field_pkgPath);
        }
        w8VarC.field_pkgPath = null;
        w8VarC.field_createTime = com.tencent.mm.sdk.platformtools.x8.i1();
        w8VarC.field_versionMd5 = str3;
        w8VarC.field_startTime = j16;
        w8VarC.field_endTime = j17;
        w8VarC.field_createTime = com.tencent.mm.sdk.platformtools.x8.i1();
        E(w8VarC);
        if (com.tencent.mm.sdk.platformtools.x8.N0(str4.split("$"))) {
            e(str4, i16, 1);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean l(java.lang.String r9, int r10, int r11, java.lang.String r12, java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 221
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.appcache.z9.l(java.lang.String, int, int, java.lang.String, java.lang.String):boolean");
    }

    public int m(String str, int i16) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || !g0.b(i16)) {
            return 0;
        }
        h(str);
        w8 w8VarW = W(str, i16, ProviderConstants.API_COLNAME_FEATURE_VERSION);
        if (w8VarW == null) {
            return 0;
        }
        return w8VarW.field_version;
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.b4
    /* renamed from: n */
    public w8 C(String str, int i16, int i17, String... strArr) {
        h(str);
        StringBuilder sb6 = new StringBuilder();
        String[] strArr2 = w8.I;
        for (int i18 = 0; i18 < 3; i18++) {
            sb6.append(strArr2[i18]);
            sb6.append("=? and ");
        }
        sb6.append("1=1");
        if (g0.a(i17)) {
            i16 = 1;
        }
        w8 w8Var = null;
        Cursor cursorK = this.f71696d.k("AppBrandWxaPkgManifestRecord", com.tencent.mm.sdk.platformtools.x8.N0(strArr) ? null : strArr, sb6.toString(), new String[]{str, String.valueOf(i16), String.valueOf(i17)}, null, null, null, 2);
        if (cursorK == null) {
            return null;
        }
        if (cursorK.moveToFirst()) {
            w8Var = new w8();
            w8Var.convertFrom(cursorK);
            w8Var.field_appId = str;
            if (i16 > 0) {
                w8Var.field_version = i16;
            }
        }
        cursorK.close();
        return w8Var;
    }

    public w8 o(String str) {
        Cursor cursorK = this.f71696d.k("AppBrandWxaPkgManifestRecord", null, "pkgPath=?", new String[]{str}, null, null, null, 2);
        if (cursorK != null) {
            try {
                if (cursorK.moveToFirst()) {
                    w8 w8Var = new w8();
                    h(w8Var.field_appId);
                    w8Var.convertFrom(cursorK);
                    cursorK.close();
                    return w8Var;
                }
            } catch (Throwable th6) {
                if (cursorK != null) {
                    try {
                        cursorK.close();
                    } catch (Throwable th7) {
                        th6.addSuppressed(th7);
                    }
                }
                throw th6;
            }
        }
        if (cursorK == null) {
            return null;
        }
        cursorK.close();
        return null;
    }

    public String p() {
        return this.f71697e.getTableName();
    }

    public boolean q(String str, int i16) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || i16 < 0) {
            return false;
        }
        h(str);
        Cursor cursorK = this.f71696d.k("AppBrandWxaPkgManifestRecord", new String[]{ProviderConstants.API_COLNAME_FEATURE_VERSION}, String.format(Locale.US, "%s=? and %s=?", "appId", "debugType"), new String[]{str, String.valueOf(i16)}, null, null, null, 2);
        if (cursorK == null) {
            return false;
        }
        boolean zMoveToFirst = cursorK.moveToFirst();
        cursorK.close();
        return zMoveToFirst;
    }

    public boolean r(w8 w8Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandWxaPkgStorage", "insertManifest, appId %s, type %d, version %d", w8Var.field_appId, Integer.valueOf(w8Var.field_debugType), Integer.valueOf(w8Var.field_version));
        h(w8Var.field_appId);
        boolean zInsert = this.f71697e.insert(w8Var);
        if (zInsert && com.tencent.mm.vfs.w6.k(w8Var.field_pkgPath)) {
            ((y8) ((w3) bv4.n0.c(w3.class))).aa(w8Var.field_pkgPath);
        }
        return zInsert;
    }

    public boolean s(w8 w8Var) {
        h(w8Var.field_appId);
        if (g0.a(w8Var.field_debugType)) {
            w8Var.field_version = 1;
        }
        return ((Boolean) t(new v9(this, w8Var))).booleanValue();
    }

    public final synchronized Object t(di5.a aVar) {
        long jB = this.f71696d.b(Thread.currentThread().getId());
        try {
        } finally {
            this.f71696d.h(jB);
        }
        return aVar.invoke();
    }

    public List u(String str, int i16) {
        if (TextUtils.isEmpty(str)) {
            return Collections.emptyList();
        }
        h(str);
        String str2 = String.format(Locale.ENGLISH, "%s like ? and %s=?", "appId", "debugType");
        try {
            Cursor cursorK = this.f71696d.k("AppBrandWxaPkgManifestRecord", null, str2, new String[]{str + "%%", String.valueOf(i16)}, null, null, null, 2);
            if (cursorK != null) {
                try {
                    if (!cursorK.isClosed() && cursorK.moveToFirst()) {
                        LinkedList linkedList = new LinkedList();
                        do {
                            w8 w8Var = new w8();
                            w8Var.convertFrom(cursorK);
                            if (!w8Var.field_appId.endsWith(ModulePkgInfo.PLUGIN_CODE)) {
                                linkedList.add(w8Var);
                            }
                        } while (cursorK.moveToNext());
                        cursorK.close();
                        return linkedList;
                    }
                } finally {
                }
            }
            List listEmptyList = Collections.emptyList();
            if (cursorK != null) {
                cursorK.close();
            }
            return listEmptyList;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandWxaPkgStorage", "selectAllIncludingModules_keyBy_appId_versionType(%s, %d), get exception:%s", str, Integer.valueOf(i16), th6);
            return Collections.emptyList();
        }
    }

    public List v(m5 m5Var, int i16, x9 x9Var, boolean z16) {
        if (m5Var == null) {
            return null;
        }
        if (!z16) {
            h(m5Var.f71275a);
        }
        try {
            Cursor cursorK = this.f71696d.k("AppBrandWxaPkgManifestRecord", null, String.format(Locale.ENGLISH, "%s=? and %s=?", "appId", "debugType"), new String[]{m5Var.toString(), String.valueOf(i16)}, null, null, "version " + x9Var.name(), 2);
            if (cursorK != null) {
                try {
                    if (!cursorK.isClosed()) {
                        if (!cursorK.moveToFirst()) {
                            cursorK.close();
                            return null;
                        }
                        LinkedList linkedList = new LinkedList();
                        do {
                            w8 w8Var = new w8();
                            w8Var.convertFrom(cursorK);
                            linkedList.add(w8Var);
                        } while (cursorK.moveToNext());
                        cursorK.close();
                        return linkedList;
                    }
                } finally {
                }
            }
            if (cursorK != null) {
                cursorK.close();
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.b4
    public gl.j0 w(String str, int i16, String str2, String[] strArr) {
        h(str);
        return W(str, i16, strArr);
    }

    public List x(String str, int i16, int i17) {
        if (TextUtils.isEmpty(str)) {
            return Collections.emptyList();
        }
        h(str);
        if (g0.a(i16)) {
            i17 = 1;
        }
        String str2 = String.format(Locale.ENGLISH, "%s like ? AND %s != ? AND %s=? ", "appId", "appId", "debugType");
        String[] strArr = {str + "%%", str + "$__PLUGINCODE__", String.valueOf(i16)};
        if (i17 > 0) {
            str2 = str2 + " AND version = " + i17;
        }
        Cursor cursorK = this.f71696d.k("AppBrandWxaPkgManifestRecord", null, str2, strArr, null, null, null, 2);
        if (cursorK != null) {
            try {
                if (cursorK.moveToFirst()) {
                    LinkedList linkedList = new LinkedList();
                    do {
                        w8 w8Var = new w8();
                        w8Var.convertFrom(cursorK);
                        if (ym5.l.c(w8Var.field_appId, str) || ym5.l.a(w8Var.field_appId, ModulePkgInfo.MAIN_MODULE_NAME)) {
                            linkedList.addLast(w8Var);
                        }
                    } while (cursorK.moveToNext());
                    cursorK.close();
                    return linkedList;
                }
            } catch (Throwable th6) {
                if (cursorK != null) {
                    try {
                        cursorK.close();
                    } catch (Throwable th7) {
                        th6.addSuppressed(th7);
                    }
                }
                throw th6;
            }
        }
        if (cursorK != null) {
            cursorK.close();
        }
        return Collections.emptyList();
    }

    public List y(String str, int i16) {
        if (TextUtils.isEmpty(str)) {
            return Collections.emptyList();
        }
        h(str);
        Cursor cursorK = this.f71696d.k("AppBrandWxaPkgManifestRecord", null, String.format(Locale.ENGLISH, "%s like ? AND %s != ? AND %s=? AND %s=?", "appId", "appId", "debugType", ProviderConstants.API_COLNAME_FEATURE_VERSION), new String[]{str + "%%", str + "$__PLUGINCODE__", String.valueOf(0), String.valueOf(i16)}, null, null, null, 2);
        if (cursorK != null) {
            try {
                if (cursorK.moveToFirst()) {
                    LinkedList linkedList = new LinkedList();
                    do {
                        w8 w8Var = new w8();
                        w8Var.convertFrom(cursorK);
                        linkedList.addLast(w8Var);
                    } while (cursorK.moveToNext());
                    cursorK.close();
                    return linkedList;
                }
            } catch (Throwable th6) {
                if (cursorK != null) {
                    try {
                        cursorK.close();
                    } catch (Throwable th7) {
                        th6.addSuppressed(th7);
                    }
                }
                throw th6;
            }
        }
        if (cursorK != null) {
            cursorK.close();
        }
        return Collections.emptyList();
    }

    public List z(String str, int i16, x9 x9Var, String... strArr) {
        h(str);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return Collections.emptyList();
        }
        Cursor cursorK = this.f71696d.k("AppBrandWxaPkgManifestRecord", strArr, String.format(Locale.US, "%s=? and %s=? ", "appId", "debugType"), new String[]{str, String.valueOf(i16)}, null, null, "version " + x9Var.name(), 2);
        if (cursorK == null) {
            return Collections.emptyList();
        }
        if (!cursorK.moveToFirst()) {
            cursorK.close();
            return Collections.emptyList();
        }
        LinkedList linkedList = new LinkedList();
        do {
            w8 w8Var = new w8();
            w8Var.convertFrom(cursorK);
            w8Var.field_appId = str;
            w8Var.field_debugType = i16;
            linkedList.add(w8Var);
        } while (cursorK.moveToNext());
        cursorK.close();
        return linkedList;
    }
}
