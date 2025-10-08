package com.google.android.gms.common.util;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes11.dex */
public class Strings {
    private static final Pattern zzaak = Pattern.compile("\\$\\{(.*?)\\}");

    private Strings() {
    }

    public static String capitalize(String str) {
        char cCharAt;
        char upperCase;
        if (str.length() == 0 || cCharAt == (upperCase = Character.toUpperCase((cCharAt = str.charAt(0))))) {
            return str;
        }
        String strSubstring = str.substring(1);
        StringBuilder sb6 = new StringBuilder(String.valueOf(strSubstring).length() + 1);
        sb6.append(upperCase);
        sb6.append(strSubstring);
        return sb6.toString();
    }

    public static String emptyToNull(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str;
    }

    public static String format(String str, Bundle bundle) {
        Matcher matcher = zzaak.matcher(str);
        if (!matcher.find()) {
            return str;
        }
        StringBuffer stringBuffer = new StringBuffer();
        do {
            String strGroup = matcher.group(1);
            Object obj = bundle.get(strGroup);
            matcher.appendReplacement(stringBuffer, obj != null ? obj.toString() : bundle.containsKey(strGroup) ? "null" : "");
        } while (matcher.find());
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    public static boolean isEmptyOrWhitespace(String str) {
        return str == null || str.trim().isEmpty();
    }

    public static String nullToEmpty(String str) {
        return str == null ? "" : str;
    }

    public static String padEnd(String str, int i16, char c16) {
        Preconditions.checkNotNull(str);
        if (str.length() >= i16) {
            return str;
        }
        StringBuilder sb6 = new StringBuilder(i16);
        sb6.append(str);
        for (int length = str.length(); length < i16; length++) {
            sb6.append(c16);
        }
        return sb6.toString();
    }
}
