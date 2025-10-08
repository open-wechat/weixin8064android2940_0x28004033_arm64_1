package com.tencent.mm.plugin.finder.assist;

import android.content.Context;
import android.content.res.Resources;
import android.text.format.DateFormat;
import com.tencent.mm.R;
import com.tenpay.android.wechat.PayuSecureEncrypt;
import dz0.pa;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import nt0.kc;

/* loaded from: classes2.dex */
public abstract class w2 {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f97150a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f97151b;

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f97152c;

    /* renamed from: d, reason: collision with root package name */
    public static final HashMap f97153d;

    /* renamed from: e, reason: collision with root package name */
    public static final String f97154e;

    static {
        new HashMap();
        f97151b = new HashMap();
        f97152c = new HashMap();
        f97153d = new HashMap();
        f97154e = com.tencent.mm.sdk.platformtools.k2.f(com.tencent.mm.sdk.platformtools.a3.f181960a);
    }

    public static String a(int i16) {
        if (i16 > 999) {
            return "\u00b7\u00b7\u00b7";
        }
        return i16 + "";
    }

    public static String b(Context context, long j16) throws Resources.NotFoundException {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        if (j16 < 3600000) {
            return "";
        }
        long timeInMillis = gregorianCalendar.getTimeInMillis();
        HashMap map = f97151b;
        boolean zContainsKey = map.containsKey(Long.valueOf(j16));
        HashMap map2 = f97152c;
        if (zContainsKey) {
            if (timeInMillis - ((Long) map.get(Long.valueOf(j16))).longValue() >= 60000) {
                map.remove(Long.valueOf(j16));
            } else if (map2.containsKey(Long.valueOf(j16))) {
                return (String) map2.get(Long.valueOf(j16));
            }
        }
        long j17 = timeInMillis - j16;
        long j18 = j17 / 3600000;
        if (j18 == 0) {
            int i16 = (int) (j17 / 60000);
            String string = context.getResources().getString(R.string.f87, Integer.valueOf(i16 >= 1 ? i16 : 1));
            map2.put(Long.valueOf(j16), string);
            map.put(Long.valueOf(j16), Long.valueOf(timeInMillis));
            return string;
        }
        int i17 = (int) j18;
        if (i17 < 24) {
            String string2 = context.getResources().getString(R.string.f86, Integer.valueOf(i17 >= 1 ? i17 : 1));
            map2.put(Long.valueOf(j16), string2);
            map.put(Long.valueOf(j16), Long.valueOf(timeInMillis));
            return string2;
        }
        GregorianCalendar gregorianCalendar2 = new GregorianCalendar();
        gregorianCalendar2.setTimeInMillis(j16);
        if (gregorianCalendar.get(1) == gregorianCalendar2.get(1)) {
            String str = "" + ((Object) DateFormat.format(context.getString(R.string.f47982fc2), j16));
            map2.put(Long.valueOf(j16), str);
            map.put(Long.valueOf(j16), Long.valueOf(timeInMillis));
            return str;
        }
        String str2 = "" + ((Object) DateFormat.format(context.getString(R.string.fcl), j16));
        map2.put(Long.valueOf(j16), str2);
        map.put(Long.valueOf(j16), Long.valueOf(timeInMillis));
        return str2;
    }

    public static String c(int i16) {
        int i17 = i16 % 60;
        int i18 = i16 / 60;
        int i19 = i18 % 60;
        int i26 = i18 / 60;
        if (i26 == 0) {
            return j(i19) + ":" + j(i17);
        }
        return j(i26) + ":" + j(i19) + ":" + j(i17);
    }

    public static String d(int i16) {
        if (i16 <= 0) {
            return "0";
        }
        if (i16 <= 999) {
            return String.valueOf(i16);
        }
        String str = f97154e;
        if (!str.equals("zh_CN") && !str.equals("zh_HK") && !str.equals("zh_TW")) {
            return i16 <= 100000 ? com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f47839es3, Double.valueOf(((i16 * 1.0f) / 1000.0f) - 0.05d)) : com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.ese, 100);
        }
        if (i16 <= 9999) {
            return String.valueOf(i16);
        }
        if (i16 > 100000) {
            return com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.es8, 10);
        }
        double dDoubleValue = new BigDecimal(((i16 * 1.0f) / 10000.0f) - 0.05d).setScale(1, RoundingMode.UP).doubleValue();
        return ((double) Math.round(dDoubleValue)) - dDoubleValue == 0.0d ? com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.es6, Integer.valueOf((int) Math.round(dDoubleValue))) : com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f47836es0, Double.valueOf(dDoubleValue));
    }

    public static String e(int i16, int i17) {
        if (i16 <= i17) {
            return String.valueOf(i16);
        }
        return i17 + "+";
    }

    public static String f(int i16) {
        if (i16 <= 0) {
            return "0";
        }
        String str = f97154e;
        if (str.equals("zh_CN") || str.equals("zh_HK") || str.equals("zh_TW")) {
            if (i16 <= 9999) {
                return String.valueOf(i16);
            }
            if (i16 >= 10000000) {
                return com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.es8, 1000);
            }
            return com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.es5, new BigDecimal(i16 / 10000.0f).setScale(1, 4).stripTrailingZeros().toPlainString());
        }
        float f16 = i16;
        if (f16 < 1000.0f) {
            return String.valueOf(i16);
        }
        if (f16 < 1000000.0f) {
            return com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f47840es4, new BigDecimal(f16 / 1000.0f).setScale(1, 4).stripTrailingZeros().toPlainString());
        }
        if (f16 >= 1.0E7f) {
            return com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.esb, PayuSecureEncrypt.ENCRYPT_VERSION_DEFAULT);
        }
        return com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f47838es2, new BigDecimal(f16 / 1000000.0f).setScale(1, 4).stripTrailingZeros().toPlainString());
    }

    public static String g(int i16, int i17) {
        ((dz0.d2) ((pa) bv4.n0.c(pa.class))).getClass();
        return i16 == 1 ? h(i17) : o(i17, false);
    }

    public static String h(long j16) {
        if (j16 <= 0) {
            return "0";
        }
        if (j16 <= 999) {
            return String.valueOf(j16);
        }
        String str = f97154e;
        return (str.equals("zh_CN") || str.equals("zh_HK") || str.equals("zh_TW")) ? j16 <= 9999 ? String.valueOf(j16) : j16 <= 99990000 ? com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f47836es0, Double.valueOf(((j16 * 1.0f) / 10000.0f) - 0.05d)) : com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.es9, 1) : j16 <= 990000 ? com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f47839es3, Double.valueOf(((j16 * 1.0f) / 1000.0f) - 0.05d)) : j16 <= 99990000 ? com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f47837es1, Double.valueOf(((j16 * 1.0f) / 1000000.0f) - 0.05d)) : com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.es_, 100);
    }

    public static String i(long j16) {
        if (j16 <= 0) {
            return "0";
        }
        String str = f97154e;
        return (str.equals("zh_CN") || str.equals("zh_HK") || str.equals("zh_TW")) ? j16 <= 9999 ? String.valueOf(j16) : j16 <= 99990000 ? com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f47836es0, Double.valueOf(((j16 * 1.0f) / 10000.0f) - 0.05d)) : com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.esc, Double.valueOf((((j16 * 1.0f) / 10000.0f) / 10000.0f) - 0.05d)) : j16 <= 999 ? String.valueOf(j16) : j16 <= 990000 ? com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f47839es3, Double.valueOf(((j16 * 1.0f) / 1000.0f) - 0.05d)) : j16 <= 990000000 ? com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.esa, Double.valueOf((((j16 * 1.0f) / 1000.0f) / 1000.0f) - 0.05d)) : com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.esf, Double.valueOf(((((j16 * 1.0f) / 10000.0f) / 10000.0f) / 10.0f) - 0.05d));
    }

    public static String j(int i16) {
        if (i16 >= 10) {
            return String.valueOf(i16);
        }
        return "0" + i16;
    }

    public static String k(Context context, long j16) throws Resources.NotFoundException {
        if (j16 < 3600000) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap map = f97151b;
        boolean zContainsKey = map.containsKey(Long.valueOf(j16));
        HashMap map2 = f97152c;
        if (zContainsKey) {
            if (jCurrentTimeMillis - ((Long) map.get(Long.valueOf(j16))).longValue() >= 60000) {
                map.remove(Long.valueOf(j16));
            } else if (map2.containsKey(Long.valueOf(j16))) {
                return (String) map2.get(Long.valueOf(j16));
            }
        }
        long j17 = jCurrentTimeMillis - j16;
        long j18 = j17 / 3600000;
        if (j18 == 0) {
            int i16 = (int) (j17 / 60000);
            String string = context.getResources().getString(R.string.f87, Integer.valueOf(i16 >= 1 ? i16 : 1));
            map2.put(Long.valueOf(j16), string);
            map.put(Long.valueOf(j16), Long.valueOf(jCurrentTimeMillis));
            return string;
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        GregorianCalendar gregorianCalendar2 = new GregorianCalendar(gregorianCalendar.get(1), gregorianCalendar.get(2), gregorianCalendar.get(5));
        long timeInMillis = j16 - gregorianCalendar2.getTimeInMillis();
        if (timeInMillis >= 0 && timeInMillis < 86400000) {
            int i17 = (int) j18;
            String string2 = context.getResources().getString(R.string.f86, Integer.valueOf(i17 >= 1 ? i17 : 1));
            map2.put(Long.valueOf(j16), string2);
            map.put(Long.valueOf(j16), Long.valueOf(jCurrentTimeMillis));
            return string2;
        }
        long timeInMillis2 = gregorianCalendar2.getTimeInMillis();
        long j19 = (j16 - timeInMillis2) + 2592000000L;
        int i18 = (int) (((timeInMillis2 + 86400000) - j16) / 86400000);
        if (j19 > 0 && i18 <= 30) {
            int i19 = i18 >= 1 ? i18 : 1;
            String quantityString = context.getResources().getQuantityString(R.plurals.f45648l, i19, Integer.valueOf(i19));
            map2.put(Long.valueOf(j16), quantityString);
            map.put(Long.valueOf(j16), Long.valueOf(jCurrentTimeMillis));
            return quantityString;
        }
        GregorianCalendar gregorianCalendar3 = new GregorianCalendar();
        gregorianCalendar3.setTimeInMillis(j16);
        if (gregorianCalendar.get(1) == gregorianCalendar3.get(1)) {
            String str = "" + ((Object) DateFormat.format(context.getString(R.string.f47982fc2), j16));
            map2.put(Long.valueOf(j16), str);
            map.put(Long.valueOf(j16), Long.valueOf(jCurrentTimeMillis));
            return str;
        }
        String str2 = "" + ((Object) DateFormat.format(context.getString(R.string.fcl), j16));
        map2.put(Long.valueOf(j16), str2);
        map.put(Long.valueOf(j16), Long.valueOf(jCurrentTimeMillis));
        return str2;
    }

    public static String l(Context context, long j16) throws Resources.NotFoundException {
        if (j16 < 3600000) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap map = f97151b;
        boolean zContainsKey = map.containsKey(Long.valueOf(j16));
        HashMap map2 = f97152c;
        if (zContainsKey) {
            if (jCurrentTimeMillis - ((Long) map.get(Long.valueOf(j16))).longValue() >= 60000) {
                map.remove(Long.valueOf(j16));
            } else if (map2.containsKey(Long.valueOf(j16))) {
                return (String) map2.get(Long.valueOf(j16));
            }
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        GregorianCalendar gregorianCalendar2 = new GregorianCalendar(gregorianCalendar.get(1), gregorianCalendar.get(2), gregorianCalendar.get(5));
        long timeInMillis = j16 - gregorianCalendar2.getTimeInMillis();
        if (timeInMillis >= 0 && timeInMillis < 86400000) {
            int i16 = (int) ((jCurrentTimeMillis - j16) / 3600000);
            String string = context.getResources().getString(R.string.f86, Integer.valueOf(i16 >= 1 ? i16 : 1));
            map2.put(Long.valueOf(j16), string);
            map.put(Long.valueOf(j16), Long.valueOf(jCurrentTimeMillis));
            return string;
        }
        long timeInMillis2 = (j16 - gregorianCalendar2.getTimeInMillis()) + 86400000;
        if (timeInMillis2 > 0 && timeInMillis2 < 86400000) {
            String string2 = context.getString(R.string.fdi);
            map2.put(Long.valueOf(j16), string2);
            map.put(Long.valueOf(j16), Long.valueOf(jCurrentTimeMillis));
            return string2;
        }
        long timeInMillis3 = j16 - (gregorianCalendar2.getTimeInMillis() - 172800000);
        if (timeInMillis3 >= 0 && timeInMillis3 < 86400000) {
            String string3 = context.getString(R.string.f47990fd2);
            map2.put(Long.valueOf(j16), string3);
            map.put(Long.valueOf(j16), Long.valueOf(jCurrentTimeMillis));
            return string3;
        }
        GregorianCalendar gregorianCalendar3 = new GregorianCalendar();
        gregorianCalendar3.setTimeInMillis(j16);
        if (gregorianCalendar.get(1) == gregorianCalendar3.get(1)) {
            String str = "" + ((Object) DateFormat.format(context.getString(R.string.f47982fc2), j16));
            map2.put(Long.valueOf(j16), str);
            map.put(Long.valueOf(j16), Long.valueOf(jCurrentTimeMillis));
            return str;
        }
        String str2 = "" + ((Object) DateFormat.format(context.getString(R.string.fcl), j16));
        map2.put(Long.valueOf(j16), str2);
        map.put(Long.valueOf(j16), Long.valueOf(jCurrentTimeMillis));
        return str2;
    }

    public static synchronized String m(Context context, long j16, Boolean bool) {
        String quantityString;
        if (j16 < 3600000) {
            return "";
        }
        long jA = kc.a();
        HashMap map = f97151b;
        if (map.containsKey(Long.valueOf(j16))) {
            if (jA - ((Long) map.get(Long.valueOf(j16))).longValue() < 60000) {
                HashMap map2 = f97152c;
                if (map2.containsKey(Long.valueOf(j16))) {
                    return (String) map2.get(Long.valueOf(j16));
                }
            } else {
                map.remove(Long.valueOf(j16));
            }
        }
        long j17 = jA - j16;
        if (j17 < 0 && j17 > -3600000) {
            j17 = 0;
        }
        if (j17 < 0) {
            String str = "" + ((Object) DateFormat.format(context.getString(R.string.fcl), j16));
            f97152c.put(Long.valueOf(j16), str);
            map.put(Long.valueOf(j16), Long.valueOf(jA));
            return str;
        }
        if (j17 / 3600000 == 0) {
            int i16 = (int) (j17 / 60000);
            if (i16 < 1) {
                i16 = 1;
            }
            String string = context.getResources().getString(R.string.f87, Integer.valueOf(i16));
            f97152c.put(Long.valueOf(j16), string);
            map.put(Long.valueOf(j16), Long.valueOf(jA));
            return string;
        }
        if (j17 <= 86400000) {
            int i17 = (int) (j17 / 3600000);
            if (i17 < 1) {
                i17 = 1;
            }
            String string2 = context.getResources().getString(R.string.f86, Integer.valueOf(i17));
            f97152c.put(Long.valueOf(j16), string2);
            map.put(Long.valueOf(j16), Long.valueOf(jA));
            return string2;
        }
        if (j17 <= 172800000) {
            String string3 = context.getString(R.string.fdi);
            f97152c.put(Long.valueOf(j16), string3);
            map.put(Long.valueOf(j16), Long.valueOf(jA));
            return string3;
        }
        if (j17 <= 259200000) {
            String string4 = context.getString(R.string.f47990fd2);
            f97152c.put(Long.valueOf(j16), string4);
            map.put(Long.valueOf(j16), Long.valueOf(jA));
            return string4;
        }
        if (j17 <= 2592000000L) {
            String quantityString2 = context.getResources().getQuantityString(R.plurals.f45648l, (int) (j17 / 86400000), Integer.valueOf((int) (j17 / 86400000)));
            f97152c.put(Long.valueOf(j16), quantityString2);
            map.put(Long.valueOf(j16), Long.valueOf(jA));
            return quantityString2;
        }
        if (j17 <= 31536000000L) {
            String quantityString3 = context.getResources().getQuantityString(R.plurals.f45649m, (int) (j17 / 2592000000L), Integer.valueOf((int) (j17 / 2592000000L)));
            f97152c.put(Long.valueOf(j16), quantityString3);
            map.put(Long.valueOf(j16), Long.valueOf(jA));
            return quantityString3;
        }
        if (bool.booleanValue()) {
            quantityString = "" + ((Object) DateFormat.format(context.getString(R.string.fcl), j16));
        } else {
            quantityString = context.getResources().getQuantityString(R.plurals.f45650n, (int) (j17 / 31536000000L), Integer.valueOf((int) (j17 / 31536000000L)));
        }
        f97152c.put(Long.valueOf(j16), quantityString);
        map.put(Long.valueOf(j16), Long.valueOf(jA));
        return quantityString;
    }

    public static String n(Context context, long j16) throws Resources.NotFoundException {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        long timeInMillis = gregorianCalendar.getTimeInMillis();
        GregorianCalendar gregorianCalendar2 = new GregorianCalendar();
        gregorianCalendar2.setTimeInMillis(j16);
        long j17 = timeInMillis - j16;
        long j18 = j17 / 3600000;
        HashMap map = f97151b;
        HashMap map2 = f97152c;
        if (j18 == 0) {
            int i16 = (int) (j17 / 60000);
            String string = context.getResources().getString(R.string.f87, Integer.valueOf(i16 >= 1 ? i16 : 1));
            map2.put(Long.valueOf(j16), string);
            map.put(Long.valueOf(j16), Long.valueOf(timeInMillis));
            return string;
        }
        GregorianCalendar gregorianCalendar3 = new GregorianCalendar(gregorianCalendar.get(1), gregorianCalendar.get(2), gregorianCalendar.get(5));
        long timeInMillis2 = j16 - gregorianCalendar3.getTimeInMillis();
        if (timeInMillis2 >= 0 && timeInMillis2 < 86400000) {
            int i17 = (int) j18;
            String string2 = context.getResources().getString(R.string.f86, Integer.valueOf(i17 >= 1 ? i17 : 1));
            map2.put(Long.valueOf(j16), string2);
            map.put(Long.valueOf(j16), Long.valueOf(timeInMillis));
            return string2;
        }
        if (gregorianCalendar.get(6) == gregorianCalendar2.get(6) + 1) {
            String string3 = context.getString(R.string.fdi);
            map2.put(Long.valueOf(j16), string3);
            map.put(Long.valueOf(j16), Long.valueOf(timeInMillis));
            return string3;
        }
        if (gregorianCalendar.get(6) == gregorianCalendar2.get(6) + 2) {
            String string4 = context.getString(R.string.f47990fd2);
            map2.put(Long.valueOf(j16), string4);
            map.put(Long.valueOf(j16), Long.valueOf(timeInMillis));
            return string4;
        }
        long timeInMillis3 = gregorianCalendar3.getTimeInMillis();
        long j19 = (j16 - timeInMillis3) + 2592000000L;
        int i18 = (int) (((timeInMillis3 + 86400000) - j16) / 86400000);
        if (j19 > 0 && i18 <= 30) {
            int i19 = i18 >= 1 ? i18 : 1;
            String quantityString = context.getResources().getQuantityString(R.plurals.f45648l, i19, Integer.valueOf(i19));
            map2.put(Long.valueOf(j16), quantityString);
            map.put(Long.valueOf(j16), Long.valueOf(timeInMillis));
            return quantityString;
        }
        if (gregorianCalendar.get(1) == gregorianCalendar2.get(1)) {
            String str = "" + ((Object) DateFormat.format(context.getString(R.string.f47982fc2), j16));
            map2.put(Long.valueOf(j16), str);
            map.put(Long.valueOf(j16), Long.valueOf(timeInMillis));
            return str;
        }
        String str2 = "" + ((Object) DateFormat.format(context.getString(R.string.fcl), j16));
        map2.put(Long.valueOf(j16), str2);
        map.put(Long.valueOf(j16), Long.valueOf(timeInMillis));
        return str2;
    }

    public static String o(int i16, boolean z16) {
        if (i16 <= 0) {
            return "0";
        }
        int i17 = z16 ? 1000000 : 100000;
        if (i16 <= 999) {
            return String.valueOf(i16);
        }
        String str = f97154e;
        return (str.equals("zh_CN") || str.equals("zh_HK") || str.equals("zh_TW")) ? i16 <= 9999 ? String.valueOf(i16) : i16 <= i17 ? com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f47836es0, Double.valueOf(((i16 * 1.0f) / 10000.0f) - 0.05d)) : com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.es8, 10) : i16 <= i17 ? com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f47839es3, Double.valueOf(((i16 * 1.0f) / 1000.0f) - 0.05d)) : com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.ese, 100);
    }

    public static CharSequence p(Context context, long j16) {
        return DateFormat.format(context.getString(R.string.fcv), j16);
    }

    public static String q(Context context, int i16, String str) throws Resources.NotFoundException {
        Map map = f97150a;
        if (((HashMap) map).get(str) == null) {
            r(context, str);
        }
        List list = (List) ((HashMap) map).get(str);
        if (i16 >= list.size() || list.get(i16) == null || ((String) list.get(i16)).equals("")) {
            r(context, str);
        }
        List list2 = (List) ((HashMap) map).get(str);
        return i16 < list2.size() ? (String) list2.get(i16) : "";
    }

    public static void r(Context context, String str) throws Resources.NotFoundException {
        String[] stringArray = context.getResources().getStringArray(R.array.f34874ae);
        ArrayList arrayList = new ArrayList();
        arrayList.add("");
        for (String str2 : stringArray) {
            arrayList.add(str2);
        }
        ((HashMap) f97150a).put(str, arrayList);
    }

    public static String s(String str, String str2) {
        if (str2 == null) {
            str2 = "";
        }
        if (str == null || str.isEmpty()) {
            return str2;
        }
        if (!str.equals(nt0.w1.s()) && !str.equals(k12.b.f285577e.A()) && !str.equals(nt0.w1.l())) {
            return str2;
        }
        if (str2.isEmpty()) {
            return "**";
        }
        return str2.charAt(0) + "**";
    }
}
