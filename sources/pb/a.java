package pb;

import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f326220a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static final char[] f326221b = {'\u4e00', '\u4e8c', '\u4e09', '\u56db', '\u4e94', '\u516d', '\u4e03', '\u516b', '\u4e5d'};

    /* renamed from: c, reason: collision with root package name */
    public static final char[] f326222c = {'\u5341', '\u767e', '\u5343', '\u4e07', '\u4ebf'};

    public final String a(int i16) {
        String str;
        String strValueOf = String.valueOf(i16);
        int length = strValueOf.length();
        char[] cArr = f326221b;
        if (length == 1) {
            if (i16 == 0) {
                return "";
            }
            return "" + cArr[i16 - 1];
        }
        if (strValueOf.length() == 2) {
            String strSubstring = strValueOf.substring(0, 1);
            o.f(strSubstring, "substring(...)");
            if (o.b(strSubstring, "1")) {
                str = "\u5341";
                if (i16 % 10 == 0) {
                    return "\u5341";
                }
            } else {
                str = "" + cArr[(i16 / 10) - 1] + '\u5341';
            }
            return str + a(i16 % 10);
        }
        if (strValueOf.length() == 3) {
            String str2 = "" + cArr[(i16 / 100) - 1] + '\u767e';
            int i17 = i16 % 100;
            if (String.valueOf(i17).length() < 2) {
                if (i17 == 0) {
                    return str2;
                }
                str2 = str2 + '\u96f6';
            }
            return str2 + a(i17);
        }
        if (strValueOf.length() == 4) {
            String str3 = "" + cArr[(i16 / 1000) - 1] + '\u5343';
            int i18 = i16 % 1000;
            if (String.valueOf(i18).length() < 3) {
                if (i18 == 0) {
                    return str3;
                }
                str3 = str3 + '\u96f6';
            }
            return str3 + a(i18);
        }
        if (strValueOf.length() != 5) {
            return "";
        }
        String str4 = "" + cArr[(i16 / 10000) - 1] + '\u4e07';
        int i19 = i16 % 10000;
        if (String.valueOf(i19).length() < 4) {
            if (i19 == 0) {
                return str4;
            }
            str4 = str4 + '\u96f6';
        }
        return str4 + a(i19);
    }
}
