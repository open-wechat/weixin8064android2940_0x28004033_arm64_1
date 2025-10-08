package kk3;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.security.MessageDigest;

/* loaded from: classes4.dex */
public final class z0 {

    /* renamed from: a, reason: collision with root package name */
    public static final z0 f291018a = new z0();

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

    public final boolean b(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.tencent.weishi", 64);
            if (packageInfo == null) {
                return false;
            }
            Signature[] signatureArr = packageInfo.signatures;
            kotlin.jvm.internal.o.d(signatureArr);
            byte[] byteArray = signatureArr[0].toByteArray();
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            kotlin.jvm.internal.o.d(messageDigest);
            messageDigest.update(byteArray);
            return x8.D0(a(messageDigest.digest()), "2A281593D71DF33374E6124E9106DF08");
        } catch (Exception e16) {
            m2.s("MicroMsg.WeSeeUtil", "checkWeishiInstalled Exception: %s", e16.getMessage());
            return false;
        }
    }
}
