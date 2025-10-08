package com.unionpay.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import xg5.a;
import xg5.d;

/* loaded from: classes11.dex */
public class UPUtils {
    public static String a(Context context, String str) {
        String strTrim;
        if (context == null) {
            return null;
        }
        try {
            strTrim = new String(d.a(0, a.b("0000000023456789abcdef12123456786789abcd".substring(0, 32)), a.b(context.getSharedPreferences("UnionPayPluginEx.pref", 0).getString(str, ""))), ProtocolPackage.ServerEncoding).trim();
        } catch (Exception unused) {
            strTrim = "";
        }
        return (strTrim != null && strTrim.endsWith("00000000")) ? strTrim.substring(0, strTrim.length() - 8) : "";
    }

    public static String b(String str) throws NoSuchAlgorithmException {
        try {
            byte[] bytes = str.getBytes();
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            messageDigest.reset();
            messageDigest.update(bytes);
            return a.a(messageDigest.digest());
        } catch (Exception unused) {
            return null;
        }
    }

    public static void c(Context context, String str, String str2) {
        String strA;
        if (context != null) {
            try {
                strA = a.a(d.a(1, a.b("0000000023456789abcdef12123456786789abcd".substring(0, 32)), (str + "00000000").getBytes(ProtocolPackage.ServerEncoding)));
            } catch (Exception unused) {
                strA = "";
            }
            String str3 = strA != null ? strA : "";
            SharedPreferences.Editor editorEdit = context.getSharedPreferences("UnionPayPluginEx.pref", 0).edit();
            editorEdit.putString(str2, str3);
            editorEdit.commit();
        }
    }

    public static native String forConfig(int i16, String str);

    public static native String forScanUrl(int i16);

    public static native String forUrl(int i16);

    public static native String forWap(int i16, String str);

    public static native String getIssuer(int i16);

    public static native String getSubject(int i16);

    public static native String getTalkingDataIdForAssist(int i16);
}
