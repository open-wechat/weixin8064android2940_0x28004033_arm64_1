package com.tencent.mm.plugin.appbrand.appcache;

import android.database.Cursor;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes8.dex */
public final class t7 {

    /* renamed from: a */
    public static final t7 f71567a = new t7();

    public static final w8 b(z9 z9Var, int i16) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(z9Var, "<this>");
        z9Var.h("@LibraryAppId");
        Cursor cursorA = z9Var.f71696d.a("select * from " + z9Var.p() + " where appId=? and debugType=? and pkgPath!=? order by version desc", new String[]{"@LibraryAppId", String.valueOf(i16), ""}, 2);
        if (cursorA != null) {
            try {
                if (!cursorA.moveToFirst()) {
                    ai5.b.a(cursorA, null);
                    return null;
                }
                w8 w8Var = new w8();
                do {
                    w8Var.convertFrom(cursorA);
                    if (f71567a.a(w8Var)) {
                        ai5.b.a(cursorA, null);
                        return w8Var;
                    }
                } while (cursorA.moveToNext());
                ai5.b.a(cursorA, null);
            } finally {
            }
        }
        return null;
    }

    public static final WxaPkgWrappingInfo c(w8 w8Var) {
        kotlin.jvm.internal.o.g(w8Var, "<this>");
        WxaPkgWrappingInfo wxaPkgWrappingInfo = new WxaPkgWrappingInfo();
        int i16 = w8Var.field_debugType;
        wxaPkgWrappingInfo.pkgVersion = i16 == 0 ? w8Var.field_version : 0;
        wxaPkgWrappingInfo.f71037e = w8Var.field_createTime;
        wxaPkgWrappingInfo.f71036d = i16;
        wxaPkgWrappingInfo.pkgPath = w8Var.field_pkgPath;
        wxaPkgWrappingInfo.f71038f = false;
        String str = w8Var.field_versionMd5;
        wxaPkgWrappingInfo.f71012md5 = str == null || str.length() == 0 ? WxaPkgWrappingInfo.d(new com.tencent.mm.vfs.r6(wxaPkgWrappingInfo.pkgPath)) : w8Var.field_versionMd5;
        return wxaPkgWrappingInfo;
    }

    public final boolean a(w8 w8Var) {
        kotlin.jvm.internal.o.g(w8Var, "<this>");
        if (999 == w8Var.field_debugType) {
            long j16 = w8Var.field_endTime;
            if (j16 > 0 && j16 <= com.tencent.mm.sdk.platformtools.x8.i1()) {
                com.tencent.mm.sdk.platformtools.m2.e("Luggage.WxaCommLibVersionUtils", "checkIsValid BETA_LIBRARY expired, endTime:" + w8Var.field_endTime, null);
                return false;
            }
        }
        if (com.tencent.mm.vfs.w6.k(w8Var.field_pkgPath)) {
            try {
                String strD = WxaPkgWrappingInfo.d(new com.tencent.mm.vfs.r6(w8Var.field_pkgPath));
                kotlin.jvm.internal.o.d(strD);
                if (kotlin.jvm.internal.o.b(strD, w8Var.field_versionMd5) || kotlin.jvm.internal.o.b(strD, w8Var.field_NewMd5)) {
                    return true;
                }
                com.tencent.mm.sdk.platformtools.m2.e("Luggage.WxaCommLibVersionUtils", "checkIsValid fileMd5 != md5, fileMd5:" + strD + ", field_versionMd5:" + w8Var.field_versionMd5 + ", field_NewMd5:" + w8Var.field_NewMd5, null);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("Luggage.WxaCommLibVersionUtils", "checkIsValid getFileMD5 failed " + e16 + ", path:" + w8Var.field_pkgPath + ", version:" + w8Var.field_version + ", versionType:" + w8Var.field_debugType, null);
            }
        }
        return false;
    }
}
