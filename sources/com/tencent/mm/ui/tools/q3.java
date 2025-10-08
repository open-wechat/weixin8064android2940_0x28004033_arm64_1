package com.tencent.mm.ui.tools;

import android.text.InputFilter;
import android.text.Spanned;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes12.dex */
public class q3 implements InputFilter {

    /* renamed from: d, reason: collision with root package name */
    public final boolean f197357d;

    /* renamed from: e, reason: collision with root package name */
    public final int f197358e;

    /* renamed from: f, reason: collision with root package name */
    public final o3 f197359f;

    /* renamed from: g, reason: collision with root package name */
    public final p3 f197360g;

    public q3(int i16, o3 o3Var) {
        this.f197357d = true;
        this.f197358e = i16;
        this.f197359f = o3Var;
    }

    public static int a(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return 0;
        }
        Matcher matcher = Pattern.compile("[\\u4e00-\\u9fa5]").matcher(str);
        int i16 = 0;
        while (matcher.find()) {
            for (int i17 = 0; i17 <= matcher.groupCount(); i17++) {
                i16++;
            }
        }
        return i16;
    }

    public static int b(int i16, String str) {
        return i16 - (com.tencent.mm.sdk.platformtools.k2.j() ? f(str) : f(str));
    }

    public static int c(int i16, String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return -1;
        }
        Pattern patternCompile = Pattern.compile("[\\u4e00-\\u9fa5]");
        int i17 = 0;
        for (int i18 = 0; i18 < str.length(); i18++) {
            StringBuilder sb6 = new StringBuilder("");
            sb6.append(str.charAt(i18));
            i17 = patternCompile.matcher(sb6.toString()).find() ? i17 + 2 : i17 + 1;
            if (i17 >= i16) {
                return i18;
            }
        }
        return -1;
    }

    public static int d(int i16, String str) {
        return com.tencent.mm.sdk.platformtools.k2.j() ? Math.round((Math.round(f(str)) - i16) / 2.0f) : f(str) - i16;
    }

    public static int e(String str, o3 o3Var) {
        if (o3Var == o3.MODE_CHINESE_AS_1) {
            if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                return 0;
            }
            return str.length();
        }
        if (o3Var == o3.MODE_CHINESE_AS_2) {
            return f(str);
        }
        if (o3Var == o3.MODE_CHINESE_AS_3) {
            return g(str);
        }
        return 0;
    }

    public static int f(String str) {
        int length = 0;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return 0;
        }
        int length2 = str.length() + a(str);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            int i16 = 0;
            while (length < str.length()) {
                char cCharAt = str.charAt(length);
                if (cCharAt >= 0 && cCharAt <= '\u007f') {
                    i16++;
                }
                length++;
            }
            length = str.length() - (a(str) + i16);
        }
        return length2 + length;
    }

    public static int g(String str) {
        int i16 = 0;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return 0;
        }
        int length = str.length();
        int i17 = 0;
        while (true) {
            int i18 = 1;
            if (i16 >= length) {
                break;
            }
            if (str.charAt(i16) > '\u007f') {
                i18 = 2;
            }
            i17 += i18;
            i16++;
        }
        return i17 % 2 != 0 ? (i17 + 1) / 2 : i17 / 2;
    }

    public static String h(String str, int i16) {
        int i17 = 0;
        for (int i18 = 0; i18 < str.length(); i18++) {
            i17 += str.charAt(i18) > '\u007f' ? 2 : 1;
            if (i17 > i16) {
                return str.substring(0, i18);
            }
        }
        return str;
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i16, int i17, Spanned spanned, int i18, int i19) {
        a45.f fVar;
        a45.e eVar;
        boolean z16 = this.f197357d;
        o3 o3Var = this.f197359f;
        int iE = z16 ? e(spanned.toString(), o3Var) : e(spanned.subSequence(0, i18).toString(), o3Var);
        int iE2 = e(charSequence.toString(), o3Var) + iE;
        int i26 = this.f197358e;
        if (iE2 <= i26) {
            return charSequence;
        }
        p3 p3Var = this.f197360g;
        if (p3Var != null && (eVar = (fVar = ((a45.d) p3Var).f998a).f1007i) != null) {
            eVar.z0(fVar.f1002d);
        }
        for (int iMin = Math.min(i26 - iE, charSequence.length()); iMin > 0; iMin--) {
            if (e(charSequence.subSequence(0, iMin).toString(), o3Var) + iE <= i26) {
                return charSequence.subSequence(0, iMin);
            }
        }
        return "";
    }

    public q3(int i16, o3 o3Var, boolean z16, p3 p3Var) {
        this.f197357d = true;
        this.f197358e = i16;
        this.f197359f = o3Var;
        this.f197357d = z16;
        this.f197360g = p3Var;
    }
}
