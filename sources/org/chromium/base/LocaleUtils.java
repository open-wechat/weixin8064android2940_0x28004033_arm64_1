package org.chromium.base;

import android.content.Context;
import android.content.res.Configuration;
import android.os.LocaleList;
import android.text.TextUtils;
import gl.d4;
import java.util.ArrayList;
import java.util.Locale;

/* loaded from: classes11.dex */
public class LocaleUtils {

    public static class ApisN {
        public static LocaleList prependToLocaleList(String str, LocaleList localeList) {
            return LocaleList.forLanguageTags(String.format("%1$s,%2$s", str, localeList.toLanguageTags().replaceFirst(String.format("(^|,)%1$s$|%1$s,", str), "")));
        }

        public static void setConfigLocales(Context context, Configuration configuration, String str) {
            configuration.setLocales(prependToLocaleList(str, context.getResources().getConfiguration().getLocales()));
        }

        public static void setLocaleList(Configuration configuration) {
            LocaleList.setDefault(configuration.getLocales());
        }
    }

    private LocaleUtils() {
    }

    public static Locale forLanguageTag(String str) {
        return getUpdatedLocaleForAndroid(Locale.forLanguageTag(str));
    }

    public static String getConfigurationLanguage(Configuration configuration) {
        Locale locale = configuration.locale;
        return locale != null ? locale.toLanguageTag() : "";
    }

    public static String getContextLanguage(Context context) {
        return getConfigurationLanguage(context.getResources().getConfiguration());
    }

    private static String getDefaultCountryCode() {
        CommandLine commandLine = CommandLine.getInstance();
        return commandLine.hasSwitch(BaseSwitches.DEFAULT_COUNTRY_CODE_AT_INSTALL) ? commandLine.getSwitchValue(BaseSwitches.DEFAULT_COUNTRY_CODE_AT_INSTALL) : Locale.getDefault().getCountry();
    }

    public static String getDefaultLocaleListString() {
        return toLanguageTags(LocaleList.getDefault());
    }

    public static String getDefaultLocaleString() {
        return toLanguageTag(Locale.getDefault());
    }

    public static String getUpdatedLanguageForAndroid(String str) {
        str.getClass();
        return !str.equals("fil") ? !str.equals("und") ? str : "" : "tl";
    }

    public static String getUpdatedLanguageForChromium(String str) {
        str.getClass();
        switch (str) {
            case "in":
                return d4.COL_ID;
            case "iw":
                return "he";
            case "ji":
                return "yi";
            case "jw":
                return "jv";
            case "tl":
                return "fil";
            case "gom":
                return "kok";
            default:
                return str;
        }
    }

    public static Locale getUpdatedLocaleForAndroid(Locale locale) {
        String language = locale.getLanguage();
        String updatedLanguageForAndroid = getUpdatedLanguageForAndroid(language);
        return updatedLanguageForAndroid.equals(language) ? locale : new Locale.Builder().setLocale(locale).setLanguage(updatedLanguageForAndroid).build();
    }

    public static Locale getUpdatedLocaleForChromium(Locale locale) {
        String language = locale.getLanguage();
        String updatedLanguageForChromium = getUpdatedLanguageForChromium(language);
        return updatedLanguageForChromium.equals(language) ? locale : new Locale.Builder().setLocale(locale).setLanguage(updatedLanguageForChromium).build();
    }

    public static boolean isBaseLanguageEqual(String str, String str2) {
        return TextUtils.equals(toBaseLanguage(str), toBaseLanguage(str2));
    }

    public static void setDefaultLocalesFromConfiguration(Configuration configuration) {
        ApisN.setLocaleList(configuration);
    }

    public static String toBaseLanguage(String str) {
        int iIndexOf = str.indexOf(45);
        return iIndexOf < 0 ? str : str.substring(0, iIndexOf);
    }

    public static String toLanguageTag(Locale locale) {
        String updatedLanguageForChromium = getUpdatedLanguageForChromium(locale.getLanguage());
        String country = locale.getCountry();
        if (updatedLanguageForChromium.equals("no") && country.equals("NO") && locale.getVariant().equals("NY")) {
            return "nn-NO";
        }
        if (country.isEmpty()) {
            return updatedLanguageForChromium;
        }
        return updatedLanguageForChromium + "-" + country;
    }

    public static String toLanguageTags(LocaleList localeList) {
        ArrayList arrayList = new ArrayList();
        for (int i16 = 0; i16 < localeList.size(); i16++) {
            arrayList.add(toLanguageTag(getUpdatedLocaleForChromium(localeList.get(i16))));
        }
        return TextUtils.join(",", arrayList);
    }

    public static void updateConfig(Context context, Configuration configuration, String str) {
        ApisN.setConfigLocales(context, configuration, str);
    }
}
