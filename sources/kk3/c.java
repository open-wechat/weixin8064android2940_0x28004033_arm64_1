package kk3;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes4.dex */
public final class c {

    /* renamed from: a */
    public static final c f290903a = new c();

    public final String a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer(bArr.length);
        for (byte b16 : bArr) {
            String hexString = Integer.toHexString(b16 & 255);
            kotlin.jvm.internal.o.f(hexString, "toHexString(...)");
            if (hexString.length() < 2) {
                stringBuffer.append(0);
            }
            String upperCase = hexString.toUpperCase();
            kotlin.jvm.internal.o.f(upperCase, "toUpperCase(...)");
            stringBuffer.append(upperCase);
        }
        return stringBuffer.toString();
    }

    public final boolean b(Context context, String packageName, String publicKey) throws PackageManager.NameNotFoundException, NoSuchAlgorithmException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(packageName, "packageName");
        kotlin.jvm.internal.o.g(publicKey, "publicKey");
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 64);
            if (packageInfo == null) {
                return false;
            }
            Signature[] signatureArr = packageInfo.signatures;
            kotlin.jvm.internal.o.d(signatureArr);
            byte[] byteArray = signatureArr[0].toByteArray();
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            kotlin.jvm.internal.o.d(messageDigest);
            messageDigest.update(byteArray);
            return x8.D0(a(messageDigest.digest()), publicKey);
        } catch (Exception e16) {
            m2.s("MicroMsg.CheckDownloadUtil", "checkInstalled " + packageName + " Exception: %s", e16.getMessage());
            return false;
        }
    }
}
