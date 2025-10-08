package com.tencent.youtu.ytcommon.auth;

import android.content.Context;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes8.dex */
public class StatisticsUtils {
    private StatisticsUtils() {
    }

    private static String encryptUid(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder();
        int length = str.length();
        for (int i16 = 0; i16 < length; i16++) {
            char cCharAt = str.charAt(i16);
            sb6.append(cCharAt + (cCharAt % length));
        }
        sb6.reverse();
        return sb6.toString();
    }

    private static char getChar(byte b16, int i16) {
        return (char) (b16 - getOffset(i16 & 1));
    }

    public static String getDeviceUid(Context context) {
        if (context.getPackageName().startsWith("com.tencent")) {
            return "com.tencent";
        }
        String imei = getIMEI(context.getApplicationContext());
        String macAddr = getMacAddr(context.getApplicationContext());
        boolean z16 = !TextUtils.isEmpty(macAddr);
        if (z16) {
            macAddr = macAddr.replaceAll(":", "");
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(imei);
        sb6.append(z16 ? macAddr : "");
        return toMD5(encryptUid(sb6.toString()));
    }

    public static String getIMEI(Context context) {
        TelephonyManager telephonyManager;
        String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        return (!TextUtils.isEmpty(string) || (telephonyManager = (TelephonyManager) context.getApplicationContext().getSystemService("phone")) == null) ? string : telephonyManager.getDeviceId();
    }

    public static String getMacAddr(Context context) {
        WifiManager wifiManager;
        WifiInfo connectionInfo;
        if (context == null || (wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi")) == null || (connectionInfo = wifiManager.getConnectionInfo()) == null) {
            return null;
        }
        return connectionInfo.getMacAddress();
    }

    private static byte getOffset(int i16) {
        return (byte) (i16 == 0 ? 65 : 97);
    }

    public static String toMD5(String str) throws NoSuchAlgorithmException {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.reset();
            messageDigest.update(str.getBytes());
            String string = new BigInteger(1, messageDigest.digest()).toString(16);
            while (string.length() < 32) {
                string = "0" + string;
            }
            return string;
        } catch (NoSuchAlgorithmException unused) {
            return "";
        }
    }
}
