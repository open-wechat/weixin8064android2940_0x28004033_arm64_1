package org.chromium.base;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import java.io.ByteArrayInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class PackageUtils {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final char[] HEX_CHAR_LOOKUP = "0123456789ABCDEF".toCharArray();
    private static final String TAG = "PackageUtils";

    private PackageUtils() {
    }

    public static String byteArrayToHexString(byte[] bArr) {
        StringBuilder sb6 = new StringBuilder((bArr.length * 3) - 1);
        for (int i16 = 0; i16 < bArr.length; i16++) {
            char[] cArr = HEX_CHAR_LOOKUP;
            sb6.append(cArr[(bArr[i16] & 240) >>> 4]);
            sb6.append(cArr[bArr[i16] & 15]);
            if (i16 < bArr.length - 1) {
                sb6.append(':');
            }
        }
        return sb6.toString();
    }

    public static PackageInfo getApplicationPackageInfo(int i16) {
        return getPackageInfo(BuildInfo.getInstance().packageName, i16);
    }

    public static List<String> getCertificateSHA256FingerprintForPackage(String str) {
        PackageInfo packageInfo = getPackageInfo(str, 64);
        if (packageInfo == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(packageInfo.signatures.length);
        for (Signature signature : packageInfo.signatures) {
            try {
                arrayList.add(byteArrayToHexString(MessageDigest.getInstance("SHA256").digest(((X509Certificate) CertificateFactory.getInstance("X509").generateCertificate(new ByteArrayInputStream(signature.toByteArray()))).getEncoded())));
            } catch (NoSuchAlgorithmException | CertificateException e16) {
                Log.w(TAG, "Exception", e16);
                return null;
            }
        }
        return arrayList;
    }

    public static PackageInfo getPackageInfo(String str, int i16) {
        try {
            return ContextUtils.getApplicationContext().getPackageManager().getPackageInfo(str, i16);
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public static int getPackageVersion(String str) {
        PackageInfo packageInfo = getPackageInfo(str, 0);
        if (packageInfo != null) {
            return packageInfo.versionCode;
        }
        return -1;
    }

    public static boolean isPackageInstalled(String str) {
        return getPackageInfo(str, 0) != null;
    }

    public static int getPackageVersion(Context context, String str) {
        return getPackageVersion(str);
    }
}
