package io.clipworks.corekit;

import ih5.a;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public class SimpleDateFormatUtils {
    public static String getTimeStringByFormatAndLocale(String str, String format, String localeStr) throws NumberFormatException {
        a aVar = a.f270140a;
        long j16 = Long.parseLong(str);
        o.g(format, "format");
        o.g(localeStr, "localeStr");
        Date date = new Date(j16);
        try {
            Locale locale = o.b(localeStr, "zh_CN") ? Locale.CHINA : o.b(localeStr, "en_US") ? Locale.US : null;
            String str2 = new SimpleDateFormat(format, locale == null ? Locale.CHINA : locale).format(date);
            return !o.b(locale, Locale.CHINA) ? str2 : aVar.a(str2);
        } catch (Exception e16) {
            o.m("formatTimestamp: ", e16);
            return null;
        }
    }
}
