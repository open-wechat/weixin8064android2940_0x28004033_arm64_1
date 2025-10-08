package com.google.android.gms.auth;

import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes6.dex */
public final class CookieUtil {
    private CookieUtil() {
    }

    public static String getCookieUrl(String str, Boolean bool) {
        Preconditions.checkNotEmpty(str);
        String str2 = zzd(bool) ? "https" : "http";
        StringBuilder sb6 = new StringBuilder(str2.length() + 3 + String.valueOf(str).length());
        sb6.append(str2);
        sb6.append("://");
        sb6.append(str);
        return sb6.toString();
    }

    public static String getCookieValue(String str, String str2, String str3, String str4, Boolean bool, Boolean bool2, Long l16) {
        StringBuilder sb6 = new StringBuilder(str);
        sb6.append('=');
        if (!TextUtils.isEmpty(str2)) {
            sb6.append(str2);
        }
        if (zzd(bool)) {
            sb6.append(";HttpOnly");
        }
        if (zzd(bool2)) {
            sb6.append(";Secure");
        }
        if (!TextUtils.isEmpty(str3)) {
            sb6.append(";Domain=");
            sb6.append(str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            sb6.append(";Path=");
            sb6.append(str4);
        }
        if (l16 != null && l16.longValue() > 0) {
            sb6.append(";Max-Age=");
            sb6.append(l16);
        }
        return sb6.toString();
    }

    private static boolean zzd(Boolean bool) {
        return bool != null && bool.booleanValue();
    }
}
