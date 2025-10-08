package com.tencent.mm.sdk.platformtools;

import android.text.TextUtils;
import java.util.List;

/* loaded from: classes9.dex */
public abstract class s9 {

    /* renamed from: a, reason: collision with root package name */
    public static final p9 f182492a;

    /* renamed from: b, reason: collision with root package name */
    public static boolean f182493b;

    static {
        p9 p9Var = new p9();
        f182492a = p9Var;
        f182493b = false;
        p9Var.f182435b = new r9();
    }

    public static boolean a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        char cCharAt = str.charAt(str.length() - 1);
        char cCharAt2 = str2.charAt(0);
        if (cCharAt == ' ' || cCharAt2 == ' ' || cCharAt == '\n' || cCharAt2 == '\n' || c(cCharAt) || c(cCharAt2)) {
            return false;
        }
        if (cCharAt == '-' || cCharAt == '/' || cCharAt == '\\') {
            return false;
        }
        if ((cCharAt2 == '-' || cCharAt2 == '/' || cCharAt2 == '\\') || d(cCharAt2)) {
            return false;
        }
        if (!d(cCharAt)) {
            if (b(cCharAt) || Character.isDigit(cCharAt)) {
                if (str.charAt(str.length() - 1) == 'n' && str.length() > 1 && str.charAt(str.length() + (-2)) == '\\') {
                    return false;
                }
                if ((str.charAt(str.length() - 1) == 's' && str.length() > 1 && str.charAt(str.length() + (-2)) == '%') && !b(cCharAt2)) {
                    return false;
                }
            } else if (!b(cCharAt2) && !Character.isDigit(cCharAt2)) {
                return false;
            }
        }
        return true;
    }

    public static boolean b(char c16) {
        return (c16 >= 'a' && c16 <= 'z') || (c16 >= 'A' && c16 <= 'Z');
    }

    public static boolean c(char c16) {
        return c16 == '\uff0c' || c16 == '\u3002' || c16 == '\uff01' || c16 == '\uff1f' || c16 == '\uff1a' || c16 == '\uff1b' || c16 == '\u3001' || c16 == '\u300c' || c16 == '\u300d';
    }

    public static boolean d(char c16) {
        return c16 == '.' || c16 == ',' || c16 == '?' || c16 == '!' || c16 == ';' || c16 == ':';
    }

    public static String e(String str) {
        Object objA;
        String str2;
        p9 p9Var = f182492a;
        p9Var.getClass();
        if (str == null) {
            str2 = null;
        } else if (str.length() == 0) {
            str2 = "";
        } else {
            try {
                objA = p9.a(str, p9Var.f182434a);
            } catch (Throwable th6) {
                m2.n("MicroMsg.WeChatBrands", th6, "compute place holders error: " + th6.getMessage() + ", input = " + str, new Object[0]);
                objA = str;
            }
            str2 = objA instanceof String ? (String) objA : (String) p9Var.f182435b.apply((List) objA);
        }
        String str3 = z.f182616a;
        if (vs4.c.a()) {
            if (str2.contains("\u5e10") || str2.contains("\u5e33")) {
                throw new IllegalArgumentException(String.format("string value [%s] is wrong", str2));
            }
        }
        return str2;
    }
}
