package rj;

import com.google.android.gms.common.util.AndroidUtilsLight;
import com.tencent.mapsdk.internal.rv;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes6.dex */
public abstract class r {
    public static String a(byte[] bArr) {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        char[] cArr2 = new char[bArr.length * 2];
        int i16 = 0;
        for (byte b16 : bArr) {
            int i17 = i16 + 1;
            cArr2[i16] = cArr[(b16 >>> 4) & 15];
            i16 = i17 + 1;
            cArr2[i17] = cArr[b16 & 15];
        }
        return new String(cArr2);
    }

    public static String b(String str) throws NoSuchAlgorithmException, IOException {
        MessageDigest messageDigest = MessageDigest.getInstance(AndroidUtilsLight.DIGEST_ALGORITHM_SHA1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(str.getBytes(rv.f32703b));
        return a(messageDigest.digest(byteArrayOutputStream.toByteArray()));
    }
}
