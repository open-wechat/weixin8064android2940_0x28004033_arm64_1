package com.tencent.mm.plugin.appbrand.appcache;

import android.database.Cursor;
import android.util.Pair;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.autogen.mmdata.rpt.WeAppPackageDeleteActionStruct;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;

/* loaded from: classes4.dex */
public abstract class w5 {

    /* renamed from: a */
    public static final byte[] f71624a = new byte[0];

    public static void a(String str, String str2, String str3) {
        for (com.tencent.mm.vfs.x1 x1Var : com.tencent.mm.vfs.w6.t(str, false)) {
            if (!com.tencent.mm.sdk.platformtools.x8.K0(x1Var.f199918b) && x1Var.f199922f) {
                String str4 = x1Var.f199918b;
                if (str4.startsWith("plugin.js") && str4.endsWith(str3)) {
                    for (com.tencent.mm.vfs.x1 x1Var2 : com.tencent.mm.vfs.w6.t(x1Var.f199917a, false)) {
                        if (!com.tencent.mm.sdk.platformtools.x8.K0(x1Var2.f199918b) && x1Var2.f199918b.equals(str2)) {
                            x1Var2.b(true);
                        }
                    }
                }
            }
        }
    }

    public static void b(String str, int i16) {
        t5 t5Var;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || (t5Var = (t5) com.tencent.mm.plugin.appbrand.app.h9.Ma(t5.class)) == null) {
            return;
        }
        synchronized (f71624a) {
            x5 x5Var = new x5();
            x5Var.field_appId = str;
            x5Var.field_version = i16;
            String[] strArr = x5.f71655t;
            if (t5Var.get(x5Var, strArr)) {
                x5Var.field_hit++;
                x5Var.field_hitTimeMS = System.currentTimeMillis();
                t5Var.update(x5Var, strArr);
            } else {
                x5Var.field_hit = 1;
                x5Var.field_hitTimeMS = System.currentTimeMillis();
                t5Var.insert(x5Var);
            }
        }
    }

    public static v5 c(long j16, u5 u5Var) {
        Cursor cursorK;
        List<w8> listEmptyList;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PluginCodePruneLRULogic", "removePluginCode sizeOfBytes:%d", Long.valueOf(j16));
        t5 t5Var = (t5) com.tencent.mm.plugin.appbrand.app.h9.Ma(t5.class);
        if (t5Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.PluginCodePruneLRULogic", "trimBy %d, lruStorage NULL", Long.valueOf(j16));
            return v5.TRIM_FAIL;
        }
        String str = String.format(Locale.US, " %s, %s ASC", "hit", "hitTimeMS");
        LinkedList linkedList = new LinkedList();
        synchronized (f71624a) {
            Cursor cursorK2 = t5Var.f71565d.k("PluginCodeUsageLRURecord", new String[]{"appId", ProviderConstants.API_COLNAME_FEATURE_VERSION}, null, null, null, null, str, 2);
            if (cursorK2 == null) {
                return v5.TRIM_FAIL;
            }
            if (!cursorK2.moveToFirst()) {
                cursorK2.close();
                return v5.TRIM_FAIL;
            }
            do {
                try {
                    try {
                        linkedList.add(Pair.create(cursorK2.getString(0), Integer.valueOf(cursorK2.getInt(1))));
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.PluginCodePruneLRULogic", "trimBy, read from cursor e = %s", e16);
                    }
                } finally {
                    cursorK2.close();
                }
            } while (cursorK2.moveToNext());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PluginCodePruneLRULogic", "plugincode size:%d", Integer.valueOf(linkedList.size()));
            z9 z9VarGa = com.tencent.mm.plugin.appbrand.app.h9.ga();
            if (z9VarGa == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.PluginCodePruneLRULogic", "trimBy %d, pkgStorage NULL", Long.valueOf(j16));
                return v5.TRIM_FAIL;
            }
            if (u5Var != null && u5Var.a()) {
                throw new InterruptedException();
            }
            Iterator it = linkedList.iterator();
            long jL = 0;
            int i16 = 0;
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                String str2 = (String) pair.first;
                int iIntValue = ((Integer) pair.second).intValue();
                String[] strArr = {"pkgPath", "versionMd5"};
                z9VarGa.h(str2);
                if (com.tencent.mm.sdk.platformtools.x8.K0(str2) || (cursorK = z9VarGa.f71696d.k("AppBrandWxaPkgManifestRecord", strArr, String.format(Locale.US, "%s=? and %s=? ", "appId", ProviderConstants.API_COLNAME_FEATURE_VERSION), new String[]{str2, String.valueOf(iIntValue)}, null, null, "version ASC", 2)) == null) {
                    listEmptyList = Collections.emptyList();
                } else if (cursorK.moveToFirst()) {
                    LinkedList linkedList2 = new LinkedList();
                    do {
                        w8 w8Var = new w8();
                        w8Var.convertFrom(cursorK);
                        w8Var.field_appId = str2;
                        w8Var.field_version = iIntValue;
                        linkedList2.add(w8Var);
                    } while (cursorK.moveToNext());
                    cursorK.close();
                    listEmptyList = linkedList2;
                } else {
                    cursorK.close();
                    listEmptyList = Collections.emptyList();
                }
                for (w8 w8Var2 : listEmptyList) {
                    jL += com.tencent.mm.vfs.w6.l(w8Var2.field_pkgPath);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PluginCodePruneLRULogic", "wxapkg appid:%s,delete path:%s,trimSize:%d", w8Var2.field_appId, w8Var2.field_pkgPath, Long.valueOf(jL));
                    com.tencent.mm.vfs.w6.h(w8Var2.field_pkgPath);
                    String str3 = w8Var2.field_appId;
                    String str4 = w8Var2.field_versionMd5;
                    if (com.tencent.mm.sdk.platformtools.x8.K0(str3) || com.tencent.mm.sdk.platformtools.x8.K0(str4)) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.PluginCodePruneLRULogic", "removeCodeCache appId or md5 null or nil!", null);
                    } else {
                        String strSubstring = str3.substring(0, str3.indexOf("$"));
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PluginCodePruneLRULogic", "removeCodeCache appId:%s,versionMd5:%s", str3, str4);
                        a(com.tencent.mm.plugin.appbrand.jsruntime.u1.a(), str4, strSubstring);
                        a(com.tencent.mm.plugin.appbrand.jsruntime.u1.c(), str4, strSubstring);
                    }
                    String str5 = w8Var2.field_appId;
                    if (com.tencent.mm.sdk.platformtools.x8.K0(str5)) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.PluginCodePruneLRULogic", "removePluginPermission appId null!", null);
                    } else {
                        String strSubstring2 = str5.substring(0, str5.indexOf("$"));
                        if (com.tencent.mm.sdk.platformtools.x8.K0(strSubstring2)) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.PluginCodePruneLRULogic", "removePluginPermission provider null!", null);
                        } else {
                            com.tencent.mm.plugin.appbrand.launching.e9 e9VarCa = com.tencent.mm.plugin.appbrand.app.h9.Ca();
                            com.tencent.mm.plugin.appbrand.launching.m9 m9VarFa = com.tencent.mm.plugin.appbrand.app.h9.Fa();
                            if (e9VarCa == null || m9VarFa == null) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PluginCodePruneLRULogic", "removePluginPermission storage null!", null);
                            } else if (m9VarFa.G0(strSubstring2) != null) {
                                com.tencent.mm.plugin.appbrand.launching.l9 l9Var = new com.tencent.mm.plugin.appbrand.launching.l9();
                                l9Var.field_appId = strSubstring2;
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PluginCodePruneLRULogic", "removePluginPermission provider:%s, ret:%b", strSubstring2, Boolean.valueOf(m9VarFa.delete(l9Var, new String[0])));
                            } else {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PluginCodePruneLRULogic", "removePluginPermission appId:%s permission null!", strSubstring2);
                            }
                        }
                    }
                    String str6 = w8Var2.field_appId;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PluginCodePruneLRULogic", "removeAppidABTestPermission", null);
                    if (com.tencent.mm.sdk.platformtools.x8.K0(str6)) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.PluginCodePruneLRULogic", "removeAppidABTestPermission appId null!", null);
                    } else if (com.tencent.mm.sdk.platformtools.x8.K0(str6.substring(0, str6.indexOf("$")))) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.PluginCodePruneLRULogic", "removeAppidABTestPermission provider null!", null);
                    } else {
                        com.tencent.mm.plugin.appbrand.launching.e9 e9VarCa2 = com.tencent.mm.plugin.appbrand.app.h9.Ca();
                        com.tencent.mm.plugin.appbrand.launching.k9 k9Var = (com.tencent.mm.plugin.appbrand.launching.k9) com.tencent.mm.plugin.appbrand.app.h9.Ma(com.tencent.mm.plugin.appbrand.launching.k9.class);
                        if (e9VarCa2 == null || k9Var == null) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PluginCodePruneLRULogic", "removeAppidABTestPermission storage null!", null);
                        }
                    }
                    i16++;
                    t5Var.x0((String) pair.first, ((Integer) pair.second).intValue());
                    if (u5Var != null && u5Var.a()) {
                        throw new InterruptedException();
                    }
                    if (jL >= j16) {
                        if (i16 > 0) {
                            WeAppPackageDeleteActionStruct weAppPackageDeleteActionStruct = new WeAppPackageDeleteActionStruct();
                            weAppPackageDeleteActionStruct.f59423d = 4L;
                            weAppPackageDeleteActionStruct.f59426g = i16;
                            weAppPackageDeleteActionStruct.f59427h = 1L;
                            weAppPackageDeleteActionStruct.k();
                        }
                        return v5.TRIMMED;
                    }
                }
            }
            return v5.TRIM_FAIL;
        }
    }
}
