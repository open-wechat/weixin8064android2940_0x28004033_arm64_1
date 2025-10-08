package com.tencent.mm.sdk.platformtools;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.LocaleList;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import java.util.Locale;

/* loaded from: classes9.dex */
public abstract class k2 {

    /* renamed from: a */
    public static Locale f182306a;

    static {
        Locale locale = LocaleList.getDefault().get(0);
        f182306a = locale;
        Locale.setDefault(locale);
    }

    public static String a(String str) {
        String strTrim = Locale.getDefault().getLanguage().trim();
        String str2 = strTrim + "_" + Locale.getDefault().getCountry().trim();
        String strTrim2 = Locale.getDefault().getScript().trim();
        return strTrim.equals("en") ? strTrim : (strTrim2 == null || !strTrim2.equals("Hans")) ? (strTrim2 == null || !strTrim2.equals("Hant")) ? str2.equals("zh_TW") ? "zh_TW" : str2.equals("zh_HK") ? "zh_HK" : (str2.equals("zh_CN") || "zh".equals(strTrim)) ? "zh_CN" : aa.c() ? str : strTrim.equals("th") ? "th" : (strTrim.equals(gl.d4.COL_ID) || strTrim.equals("in")) ? gl.d4.COL_ID : strTrim.equals("vi") ? "vi" : strTrim.equals("pt") ? "pt" : strTrim.equals("es") ? "es" : strTrim.equals("ru") ? "ru" : strTrim.equals("ar") ? "ar" : strTrim.equals("ja") ? "ja" : strTrim.equals("it") ? "it" : strTrim.equals("ko") ? "ko" : strTrim.equals("ms") ? "ms" : strTrim.equals("tr") ? "tr" : strTrim.equals("de") ? "de" : strTrim.equals("fr") ? "fr" : str : str2.equals("zh_TW") ? "zh_TW" : "zh_HK" : "zh_CN";
    }

    public static String b(Context context, String str, int i16, String str2) throws Resources.NotFoundException {
        if (TextUtils.isEmpty(str) || k(str)) {
            return str2;
        }
        String[] stringArray = context.getResources().getStringArray(i16);
        String str3 = null;
        if (stringArray.length != 19) {
            m2.e("MicroMsg.LocaleUtil", "get translate languageName failed, language count not paired, languageName count: " + stringArray.length + ", Locales count: 19", null);
            return str2;
        }
        for (int i17 = 0; i17 < stringArray.length; i17++) {
            if (str.equalsIgnoreCase(j2.f182293a[i17])) {
                str3 = stringArray[i17];
            }
        }
        return TextUtils.isEmpty(str3) ? str2 : str3;
    }

    public static String c(Context context) {
        String strP;
        try {
            strP = p(context);
        } catch (Throwable th6) {
            m2.n("MicroMsg.LocaleUtil", th6, "getActualTranslateLanguageCode error", new Object[0]);
            strP = "language_default";
        }
        return strP.equalsIgnoreCase("language_default") ? f(context) : strP;
    }

    public static String d() {
        return a("en");
    }

    public static String e() {
        return Locale.getDefault().getCountry().trim();
    }

    public static String f(Context context) {
        String strO;
        try {
            strO = o(context.getSharedPreferences(a3.e(), 4), context);
        } catch (Throwable th6) {
            m2.n("MicroMsg.LocaleUtil", th6, "getCurrentLanguage error", new Object[0]);
            strO = "language_default";
        }
        return strO.equalsIgnoreCase("language_default") ? d() : strO;
    }

    public static String g(Context context, int i16, int i17) throws Resources.NotFoundException {
        String[] stringArray = context.getResources().getStringArray(i16);
        String strO = o(context.getSharedPreferences(a3.e(), 4), context);
        if (strO == null) {
            return context.getString(i17);
        }
        String[] strArr = j2.f182293a;
        int i18 = 0;
        for (int i19 = 0; i19 < 19; i19++) {
            if (strArr[i19].equals(strO)) {
                return stringArray[i18];
            }
            i18++;
        }
        return context.getString(i17);
    }

    public static String h(Context context) {
        if (r4.H(a3.e()).contains("language_key")) {
            return r4.H(a3.e()).getString("language_key", "language_default");
        }
        if (context == null) {
            return "language_default";
        }
        String string = context.getSharedPreferences(a3.e(), 4).getString("language_key", "language_default");
        r4.H(a3.e()).putString("language_key", string);
        m2.j("MicroMsg.LocaleUtil", "getSettingLanguage save Language:%s, result:%s", string, Boolean.TRUE);
        return string;
    }

    public static Locale i(Context context) {
        String strN = n(context.getSharedPreferences(a3.e(), 4), context);
        if (strN.equals("language_default")) {
            t(context, Locale.ENGLISH);
            return Locale.getDefault();
        }
        Locale localeR = r(strN);
        t(context, localeR);
        return localeR;
    }

    public static boolean j() {
        String strD = d();
        return strD.equals("zh_CN") || strD.equals("zh_TW") || strD.equals("zh_HK");
    }

    public static boolean k(String str) {
        if (str == null || str.trim().isEmpty()) {
            return false;
        }
        return str.equalsIgnoreCase("language_default");
    }

    public static boolean l() {
        return d().equals("zh_CN");
    }

    public static boolean m() {
        return d().equals("zh_TW") || d().equals("zh_HK");
    }

    public static String n(SharedPreferences sharedPreferences, Context context) {
        String strH = h(context);
        if (strH.length() > 0 && !strH.equals("language_default")) {
            g8.a("language_key", strH);
            return strH;
        }
        String strA = a("en");
        g8.a("language_key", strA);
        return strA;
    }

    public static String o(SharedPreferences sharedPreferences, Context context) {
        String strH = h(context);
        return !x8.K0(strH) ? strH : "language_default";
    }

    public static String p(Context context) {
        String string = r4.H(a3.e()).getString("translate_language_code_key", null);
        m2.j("MicroMsg.LocaleUtil", "loadTranslateLanguageSettings, languageCode: " + string, null);
        if (string != null && !string.trim().isEmpty()) {
            return string;
        }
        m2.s("MicroMsg.LocaleUtil", "loadTranslateLanguageSettings, translate languageCode not exits, returns default.", null);
        return "language_default";
    }

    public static boolean q(Context context, String str) {
        m2.s("MicroMsg.LocaleUtil", "will save translate languageCode: " + str, null);
        if (TextUtils.isEmpty(str)) {
            str = "language_default";
        }
        r4.H(a3.e()).putString("translate_language_code_key", str);
        m2.s("MicroMsg.LocaleUtil", "save translate languageCode successfully.", null);
        g8.a("translate_language_code_key", str);
        return true;
    }

    public static Locale r(String str) {
        if (str.equals("zh_TW")) {
            return Locale.TAIWAN;
        }
        if (str.equals("zh_HK")) {
            return new Locale("zh", "HK");
        }
        if (str.equals("en")) {
            return Locale.ENGLISH;
        }
        if (str.equals("zh_CN")) {
            return Locale.CHINA;
        }
        if (aa.c()) {
            return Locale.ENGLISH;
        }
        if (str.equalsIgnoreCase("th") || str.equalsIgnoreCase(gl.d4.COL_ID) || str.equalsIgnoreCase("in") || str.equalsIgnoreCase("vi") || str.equalsIgnoreCase("pt") || str.equalsIgnoreCase("es") || str.equalsIgnoreCase("ru") || str.equalsIgnoreCase("ar") || str.equalsIgnoreCase("ja") || str.equalsIgnoreCase("it") || str.equalsIgnoreCase("ko") || str.equalsIgnoreCase("ms") || str.equalsIgnoreCase("tr") || str.equalsIgnoreCase("de") || str.equalsIgnoreCase("fr")) {
            return new Locale(str);
        }
        m2.e("MicroMsg.LocaleUtil", "transLanguageToLocale country = ".concat(str), null);
        return Locale.ENGLISH;
    }

    public static String s(Locale locale) {
        String language = locale.getLanguage();
        String script = locale.getScript();
        String upperCase = locale.getCountry().toUpperCase();
        if (script != null && script.equals("Hans")) {
            return "zh_CN";
        }
        if (script != null && script.equals("Hant")) {
            return (upperCase == null || !upperCase.equals("TW")) ? "zh_HK" : "zh_TW";
        }
        if (!language.equals("zh")) {
            return language;
        }
        if (x8.K0(upperCase)) {
            return "zh_CN";
        }
        return language + "_" + upperCase;
    }

    public static void t(Context context, Locale locale) {
        try {
            m2.j("MicroMsg.LocaleUtil", "updateApplicationResourceLocale:" + locale.getLanguage(), null);
            Resources resources = context.getResources();
            Configuration configuration = resources.getConfiguration();
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            configuration.locale = locale;
            resources.updateConfiguration(configuration, displayMetrics);
            Resources.getSystem().updateConfiguration(configuration, displayMetrics);
            d9.f182035a = s(locale);
            t9.a();
            k9 k9Var = s9.f182492a.f182434a;
            if (k9Var != null) {
                k9Var.reload();
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.LocaleUtil", e16, "updateApplicationResourceLocale err~~~", new Object[0]);
        }
    }
}
