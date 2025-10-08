package com.tencent.maas.utils;

import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.l;
import ph5.c1;
import wk5.n0;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\t\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u0004\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0014\u0010\n\u001a\u00060\bj\u0002`\t*\u00060\bj\u0002`\tH\u0002J\u0018\u0010\u000e\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002J\u0014\u0010\u000f\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\bj\u0002`\tH\u0002J\u001a\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002H\u0002J \u0010\u0018\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0002R\u0014\u0010\u0019\u001a\u00020\u00028\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\b\u0019\u0010\u001a\u00a8\u0006\u001d"}, d2 = {"Lcom/tencent/maas/utils/MaasSDKTimestampUtils;", "", "", FFmpegMetadataRetriever.METADATA_KEY_DATE, "parseDateNumber2Capital", "", "number", "convertToSimplifiedChinese", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "trim0", "", "longitude", "latitude", "getLocationString", "convertToSimplifiedChineseForYear", "tag", "msg", "Loh5/f0;", "log", "", "timestampMs", TPReportKeys.PlayerStep.PLAYER_FORMAT, "localeStr", "formatTimestamp", "TAG", "Ljava/lang/String;", "<init>", "()V", "MaasSDK_release"}, k = 1, mv = {1, 5, 1})
/* loaded from: classes10.dex */
public final class MaasSDKTimestampUtils {
    public static final MaasSDKTimestampUtils INSTANCE = new MaasSDKTimestampUtils();
    private static final String TAG = "MaasSDKTimestamp";

    private MaasSDKTimestampUtils() {
    }

    private final String convertToSimplifiedChinese(int number) throws NumberFormatException {
        String[] strArr = {"\u96f6", "\u4e00", "\u4e8c", "\u4e09", "\u56db", "\u4e94", "\u516d", "\u4e03", "\u516b", "\u4e5d"};
        String[] strArr2 = {"", "\u5341", "\u767e", "\u5343", "\u4e07", "\u5341", "\u767e", "\u5343", "\u4ebf", "\u5341", "\u767e", "\u5343", "\u5146"};
        String strValueOf = String.valueOf(number);
        if (strValueOf == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        char[] charArray = strValueOf.toCharArray();
        o.f(charArray, "(this as java.lang.String).toCharArray()");
        StringBuffer stringBuffer = new StringBuffer();
        int length = charArray.length - 1;
        if (length >= 0) {
            int i16 = 0;
            while (true) {
                int i17 = i16 + 1;
                Integer numValueOf = Integer.valueOf(String.valueOf(charArray[i16]));
                o.f(numValueOf, "valueOf(digits[i].toString())");
                int iIntValue = numValueOf.intValue();
                String str = strArr[iIntValue];
                int length2 = (charArray.length - i16) - 1;
                String str2 = strArr2[length2];
                if (iIntValue == 0 && length2 % 4 == 0) {
                    stringBuffer.append(str2);
                } else if (iIntValue == 0) {
                    stringBuffer.append(str);
                } else if (iIntValue == 1 && length2 % 4 == 1) {
                    stringBuffer.append(str2);
                } else {
                    stringBuffer.append(str);
                    stringBuffer.append(str2);
                }
                if (i17 > length) {
                    break;
                }
                i16 = i17;
            }
        }
        String string = stringBuffer.toString();
        o.f(string, "sb.toString()");
        return string;
    }

    private final String convertToSimplifiedChineseForYear(StringBuilder number) {
        Map mapJ = c1.j(new l('0', '\u96f6'), new l('1', '\u4e00'), new l('2', '\u4e8c'), new l('3', '\u4e09'), new l('4', '\u56db'), new l('5', '\u4e94'), new l('6', '\u516d'), new l('7', '\u4e03'), new l('8', '\u516b'), new l('9', '\u4e5d'));
        int i16 = 0;
        int i17 = 0;
        while (i16 < number.length()) {
            char cCharAt = number.charAt(i16);
            int i18 = i17 + 1;
            if ('0' <= cCharAt && cCharAt <= '9') {
                Character ch6 = (Character) mapJ.get(Character.valueOf(cCharAt));
                if (ch6 == null) {
                    throw new IllegalStateException("ignored".toString());
                }
                number.setCharAt(i17, ch6.charValue());
            }
            i16++;
            i17 = i18;
        }
        String string = number.toString();
        o.f(string, "number.toString()");
        return string;
    }

    private final String getLocationString(double longitude, double latitude) {
        String str = latitude > 0.0d ? "N" : ExifInterface.LATITUDE_SOUTH;
        String str2 = longitude > 0.0d ? ExifInterface.LONGITUDE_EAST : ExifInterface.LONGITUDE_WEST;
        int i16 = (int) latitude;
        double d16 = 60;
        int i17 = (int) longitude;
        return i16 + '\u00b0' + (Math.abs(latitude - i16) * d16) + '\'' + str + ' ' + i17 + '\u00b0' + (Math.abs(longitude - i17) * d16) + '\'' + str2;
    }

    private final void log(String str, String str2) {
    }

    private final String parseDateNumber2Capital(String date) {
        Integer numValueOf;
        if (date == null || date.length() == 0) {
            return "";
        }
        if (date.charAt(n0.E(date)) != '\u65e5' && date.charAt(n0.E(date)) != '\u5929') {
            return date;
        }
        StringBuilder sb6 = new StringBuilder(date);
        int i16 = 0;
        int i17 = 0;
        while (i16 < sb6.length()) {
            char cCharAt = sb6.charAt(i16);
            int i18 = i17 + 1;
            MaasSDKTimestampUtils maasSDKTimestampUtils = INSTANCE;
            maasSDKTimestampUtils.log(TAG, o.m("parse date, char: ", Character.valueOf(cCharAt)));
            if ((cCharAt == '\u65e5' || cCharAt == '\u5929') || cCharAt == '\u6708') {
                int i19 = i17 - 1;
                String str = "";
                while (true) {
                    if (i19 >= -1) {
                        Integer numValueOf2 = null;
                        try {
                            numValueOf = Integer.valueOf(Integer.parseInt(String.valueOf(sb6.charAt(i19))));
                        } catch (Exception unused) {
                            numValueOf = null;
                        }
                        if (numValueOf == null) {
                            try {
                                numValueOf2 = Integer.valueOf(Integer.parseInt(str));
                            } catch (Exception unused2) {
                            }
                            if (numValueOf2 != null) {
                                o.f(sb6.replace(i19 + 1, i17, INSTANCE.convertToSimplifiedChinese(numValueOf2.intValue())), "this.replace(startIndex, endIndex, value)");
                            }
                        } else {
                            str = numValueOf + str;
                            i19--;
                        }
                    }
                }
            } else if (cCharAt == '\u5e74' && i17 >= 4) {
                int i26 = i17 - 1;
                char cCharAt2 = sb6.charAt(i26);
                if ('0' <= cCharAt2 && cCharAt2 <= '9') {
                    int i27 = i17 - 2;
                    char cCharAt3 = sb6.charAt(i27);
                    if ('0' <= cCharAt3 && cCharAt3 <= '9') {
                        int i28 = i17 - 3;
                        char cCharAt4 = sb6.charAt(i28);
                        if ('0' <= cCharAt4 && cCharAt4 <= '9') {
                            int i29 = i17 - 4;
                            char cCharAt5 = sb6.charAt(i29);
                            if ('0' <= cCharAt5 && cCharAt5 <= '9') {
                                StringBuilder sb7 = new StringBuilder();
                                sb7.append(sb6.charAt(i29));
                                sb7.append(sb6.charAt(i28));
                                sb7.append(sb6.charAt(i27));
                                sb7.append(sb6.charAt(i26));
                                o.f(sb6.replace(i29, i17, maasSDKTimestampUtils.convertToSimplifiedChineseForYear(maasSDKTimestampUtils.trim0(sb7))), "this.replace(startIndex, endIndex, value)");
                            }
                        }
                    }
                }
            }
            i16++;
            i17 = i18;
        }
        String string = sb6.toString();
        o.f(string, "realResultDate.toString()");
        return string;
    }

    private final StringBuilder trim0(StringBuilder sb6) {
        if (!n0.e0(sb6, '0', false, 2, null)) {
            return sb6;
        }
        int i16 = 0;
        for (int i17 = 0; i17 < sb6.length(); i17++) {
            if (sb6.charAt(i17) == '0') {
                i16++;
            }
        }
        return i16 == sb6.length() ? new StringBuilder("0") : new StringBuilder(n0.U(sb6, 0, i16));
    }

    public final String formatTimestamp(long timestampMs, String format, String localeStr) {
        o.g(format, "format");
        o.g(localeStr, "localeStr");
        Date date = new Date(timestampMs);
        try {
            Locale locale = o.b(localeStr, "zh_CN") ? Locale.CHINA : o.b(localeStr, "en_US") ? Locale.US : null;
            String str = new SimpleDateFormat(format, locale == null ? Locale.CHINA : locale).format(date);
            if (!o.b(locale, Locale.CHINA)) {
                INSTANCE.log(TAG, o.m("result: ", str));
                return str;
            }
            String dateNumber2Capital = parseDateNumber2Capital(str);
            INSTANCE.log(TAG, o.m("result: ", dateNumber2Capital));
            return dateNumber2Capital;
        } catch (Exception e16) {
            log("ParseDateFormat error", e16.getMessage());
            return null;
        }
    }
}
