package rk5;

import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public abstract class a {
    public static final String a(String str) {
        o.g(str, "<this>");
        boolean z16 = false;
        if (str.length() == 0) {
            return str;
        }
        char cCharAt = str.charAt(0);
        if ('a' <= cCharAt && cCharAt < '{') {
            z16 = true;
        }
        if (!z16) {
            return str;
        }
        char upperCase = Character.toUpperCase(cCharAt);
        String strSubstring = str.substring(1);
        o.f(strSubstring, "substring(...)");
        return upperCase + strSubstring;
    }

    public static final boolean b(String str, int i16, boolean z16) {
        char cCharAt = str.charAt(i16);
        return z16 ? 'A' <= cCharAt && cCharAt < '[' : Character.isUpperCase(cCharAt);
    }

    public static final String c(String str) {
        o.g(str, "<this>");
        StringBuilder sb6 = new StringBuilder(str.length());
        int length = str.length();
        for (int i16 = 0; i16 < length; i16++) {
            char cCharAt = str.charAt(i16);
            if ('A' <= cCharAt && cCharAt < '[') {
                cCharAt = Character.toLowerCase(cCharAt);
            }
            sb6.append(cCharAt);
        }
        String string = sb6.toString();
        o.f(string, "toString(...)");
        return string;
    }
}
