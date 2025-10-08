package com.tencent.mm.sdk.platformtools;

import android.telephony.TelephonyManager;
import java.util.TimeZone;

/* loaded from: classes9.dex */
public abstract class x9 {
    public static boolean a() {
        String strO = k2.o(a3.f181960a.getSharedPreferences(a3.e(), 0), a3.f181960a);
        String strD = k2.d();
        if (strO.equals("language_default")) {
            strO = strD;
        }
        if (!strO.equals("zh_CN")) {
            return true;
        }
        if (TimeZone.getDefault().getRawOffset() != TimeZone.getTimeZone("GMT+08:00").getRawOffset()) {
            return true;
        }
        TelephonyManager telephonyManager = (TelephonyManager) a3.f181960a.getSystemService("phone");
        if (telephonyManager != null) {
            String networkCountryIso = telephonyManager.getNetworkCountryIso();
            if (!x8.K0(networkCountryIso) && !networkCountryIso.contains("cn") && !networkCountryIso.contains("CN")) {
                return true;
            }
        }
        return false;
    }
}
