package wk5;

import java.util.Locale;

/* loaded from: classes10.dex */
public abstract class i0 extends h0 {
    public static final String j(String str, Locale locale) {
        kotlin.jvm.internal.o.g(str, "<this>");
        kotlin.jvm.internal.o.g(locale, "locale");
        if (!(str.length() > 0)) {
            return str;
        }
        char cCharAt = str.charAt(0);
        if (!Character.isLowerCase(cCharAt)) {
            return str;
        }
        StringBuilder sb6 = new StringBuilder();
        char titleCase = Character.toTitleCase(cCharAt);
        if (titleCase != Character.toUpperCase(cCharAt)) {
            sb6.append(titleCase);
        } else {
            String strSubstring = str.substring(0, 1);
            kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
            String upperCase = strSubstring.toUpperCase(locale);
            kotlin.jvm.internal.o.f(upperCase, "toUpperCase(...)");
            sb6.append(upperCase);
        }
        String strSubstring2 = str.substring(1);
        kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
        sb6.append(strSubstring2);
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public static final byte[] k(String str) {
        kotlin.jvm.internal.o.g(str, "<this>");
        byte[] bytes = str.getBytes(c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        return bytes;
    }

    public static final boolean l(String str, String suffix, boolean z16) {
        kotlin.jvm.internal.o.g(str, "<this>");
        kotlin.jvm.internal.o.g(suffix, "suffix");
        return !z16 ? str.endsWith(suffix) : p(str, str.length() - suffix.length(), suffix, 0, suffix.length(), true);
    }

    public static /* synthetic */ boolean m(String str, String str2, boolean z16, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        return l(str, str2, z16);
    }

    public static final boolean n(String str, String str2, boolean z16) {
        return str == null ? str2 == null : !z16 ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    public static /* synthetic */ boolean o(String str, String str2, boolean z16, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        return n(str, str2, z16);
    }

    public static final boolean p(String str, int i16, String other, int i17, int i18, boolean z16) {
        kotlin.jvm.internal.o.g(str, "<this>");
        kotlin.jvm.internal.o.g(other, "other");
        return !z16 ? str.regionMatches(i16, other, i17, i18) : str.regionMatches(z16, i16, other, i17, i18);
    }

    public static final String q(CharSequence charSequence, int i16) {
        kotlin.jvm.internal.o.g(charSequence, "<this>");
        int i17 = 1;
        if (!(i16 >= 0)) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i16 + '.').toString());
        }
        if (i16 == 0) {
            return "";
        }
        if (i16 == 1) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            char cCharAt = charSequence.charAt(0);
            char[] cArr = new char[i16];
            for (int i18 = 0; i18 < i16; i18++) {
                cArr[i18] = cCharAt;
            }
            return new String(cArr);
        }
        StringBuilder sb6 = new StringBuilder(charSequence.length() * i16);
        if (1 <= i16) {
            while (true) {
                sb6.append(charSequence);
                if (i17 == i16) {
                    break;
                }
                i17++;
            }
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.d(string);
        return string;
    }

    public static final String r(String str, String oldValue, String newValue, boolean z16) {
        kotlin.jvm.internal.o.g(str, "<this>");
        kotlin.jvm.internal.o.g(oldValue, "oldValue");
        kotlin.jvm.internal.o.g(newValue, "newValue");
        int i16 = 0;
        int iF = n0.F(str, oldValue, 0, z16);
        if (iF < 0) {
            return str;
        }
        int length = oldValue.length();
        int i17 = length >= 1 ? length : 1;
        int length2 = (str.length() - length) + newValue.length();
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb6 = new StringBuilder(length2);
        do {
            sb6.append((CharSequence) str, i16, iF);
            sb6.append(newValue);
            i16 = iF + length;
            if (iF >= str.length()) {
                break;
            }
            iF = n0.F(str, oldValue, iF + i17, z16);
        } while (iF > 0);
        sb6.append((CharSequence) str, i16, str.length());
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public static String s(String str, char c16, char c17, boolean z16, int i16, Object obj) {
        if ((i16 & 4) != 0) {
            z16 = false;
        }
        kotlin.jvm.internal.o.g(str, "<this>");
        if (!z16) {
            String strReplace = str.replace(c16, c17);
            kotlin.jvm.internal.o.f(strReplace, "replace(...)");
            return strReplace;
        }
        StringBuilder sb6 = new StringBuilder(str.length());
        for (int i17 = 0; i17 < str.length(); i17++) {
            char cCharAt = str.charAt(i17);
            if (b.c(cCharAt, c16, z16)) {
                cCharAt = c17;
            }
            sb6.append(cCharAt);
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public static /* synthetic */ String t(String str, String str2, String str3, boolean z16, int i16, Object obj) {
        if ((i16 & 4) != 0) {
            z16 = false;
        }
        return r(str, str2, str3, z16);
    }

    public static final String u(String str, String oldValue, String newValue, boolean z16) {
        kotlin.jvm.internal.o.g(str, "<this>");
        kotlin.jvm.internal.o.g(oldValue, "oldValue");
        kotlin.jvm.internal.o.g(newValue, "newValue");
        int I = n0.I(str, oldValue, 0, z16, 2, null);
        return I < 0 ? str : n0.X(str, I, oldValue.length() + I, newValue).toString();
    }

    public static /* synthetic */ String v(String str, String str2, String str3, boolean z16, int i16, Object obj) {
        if ((i16 & 4) != 0) {
            z16 = false;
        }
        return u(str, str2, str3, z16);
    }

    public static final boolean w(String str, String prefix, boolean z16) {
        kotlin.jvm.internal.o.g(str, "<this>");
        kotlin.jvm.internal.o.g(prefix, "prefix");
        return !z16 ? str.startsWith(prefix) : p(str, 0, prefix, 0, prefix.length(), z16);
    }

    public static /* synthetic */ boolean x(String str, String str2, boolean z16, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        return w(str, str2, z16);
    }
}
