package com.tencent.mm.wallet_core.model;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public abstract class n1 {

    /* renamed from: a */
    public static long f200594a;

    public static boolean a(int i16, int i17) {
        return i16 == 385 && (i17 == 0 || i17 == 1 || i17 == 16);
    }

    public static boolean b(int i16, int i17) {
        return i16 == 398 || (i16 == 385 && (i17 == 74 || i17 == 75)) || i16 == 1544 || i16 == 1582 || i16 == 498 || i16 == 397 || i16 == 1575 || i16 == 1639 || i16 == 556 || i16 == 422;
    }

    public static void c(String str, String str2, String str3, int i16, String str4) {
        if (str3 == null || str3.length() <= 0) {
            return;
        }
        String strTrim = null;
        try {
            if (Character.isDigit(str3.charAt(0))) {
                for (int i17 = 0; i17 < str3.length(); i17++) {
                    char cCharAt = str3.charAt(i17);
                    if (!Character.isDigit(cCharAt) && !".".equalsIgnoreCase(String.valueOf(cCharAt))) {
                        strTrim = str3.substring(i17).trim();
                        str3 = str3.substring(0, i17 - 1).trim();
                    }
                }
            } else {
                for (int i18 = 0; i18 < str3.length(); i18++) {
                    char cCharAt2 = str3.charAt(i18);
                    if (Character.isDigit(cCharAt2) || ".".equalsIgnoreCase(String.valueOf(cCharAt2))) {
                        strTrim = str3.substring(0, i18 - 1).trim();
                        str3 = str3.substring(i18).trim();
                    }
                }
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.WalletReportUtil", "", e16);
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10756, str, str2, str3, strTrim, Integer.valueOf(i16), str4);
    }

    public static void d(int i16, int i17) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12097, Integer.valueOf(i16), Integer.valueOf(i17), Long.valueOf(System.currentTimeMillis()));
    }
}
