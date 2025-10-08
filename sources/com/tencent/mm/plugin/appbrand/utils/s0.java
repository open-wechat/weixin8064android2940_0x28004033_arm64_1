package com.tencent.mm.plugin.appbrand.utils;

import android.content.ComponentName;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes8.dex */
public abstract class s0 {

    /* renamed from: a */
    public static final Set f85295a = new HashSet();

    /* renamed from: b */
    public static final char[] f85296b = {'<', '>', '\"', '\'', '&', ' ', '\''};

    /* renamed from: c */
    public static final String[] f85297c = {"&lt;", "&gt;", "&quot;", "&apos;", "&amp;", "&nbsp;", "&#39;"};

    public static String a(ComponentName componentName) throws PackageManager.NameNotFoundException {
        PackageManager packageManager;
        if (componentName == null || (packageManager = com.tencent.mm.sdk.platformtools.a3.f181960a.getPackageManager()) == null) {
            return "[UNKNOWN]";
        }
        try {
            ActivityInfo activityInfo = packageManager.getActivityInfo(componentName, 128);
            if (activityInfo != null) {
                return activityInfo.taskAffinity;
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandUtil", "getActivityTaskAffinity e = %s", e16);
        }
        return "[UNKNOWN]";
    }

    public static String b(int i16, Object... objArr) {
        return com.tencent.mm.sdk.platformtools.a3.f181964e.getString(i16, objArr);
    }

    public static String c(String str) {
        char[] cArr;
        String[] strArr;
        int i16;
        StringBuffer stringBuffer = new StringBuffer();
        int length = str.length();
        int length2 = 0;
        while (length2 < length) {
            int i17 = 0;
            while (true) {
                cArr = f85296b;
                int length3 = cArr.length;
                strArr = f85297c;
                if (i17 >= length3) {
                    break;
                }
                String str2 = strArr[i17];
                int i18 = 0;
                while (i18 < str2.length() && (i16 = length2 + i18) < length && str2.charAt(i18) == str.charAt(i16)) {
                    i18++;
                }
                if (i18 == str2.length()) {
                    break;
                }
                i17++;
            }
            if (i17 != cArr.length) {
                stringBuffer.append(cArr[i17]);
                length2 += strArr[i17].length();
            } else {
                stringBuffer.append(str.charAt(length2));
                length2++;
            }
        }
        return stringBuffer.toString();
    }

    public static String d(String str) {
        if (str == null) {
            return null;
        }
        return str.replace('\u2028', '\n').replace('\u2029', '\n');
    }
}
