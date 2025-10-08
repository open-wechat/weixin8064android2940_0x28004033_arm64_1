package rj;

import com.tencent.mm.sdk.platformtools.m2;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes8.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f346437a = new a();

    public final byte[] a(byte[] encryptedData, byte[] key) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        kotlin.jvm.internal.o.g(encryptedData, "encryptedData");
        kotlin.jvm.internal.o.g(key, "key");
        try {
            byte[] bArrP = ph5.v.p(encryptedData, 0, (encryptedData.length - 12) - 16);
            byte[] bArrP2 = ph5.v.p(encryptedData, (encryptedData.length - 12) - 16, encryptedData.length - 16);
            byte[] bArrW = ph5.v.w(bArrP, ph5.v.p(encryptedData, encryptedData.length - 16, encryptedData.length));
            SecretKeySpec secretKeySpec = new SecretKeySpec(key, "AES");
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, secretKeySpec, new GCMParameterSpec(128, bArrP2));
            return cipher.doFinal(bArrW);
        } catch (Exception e16) {
            m2.n("AESGCMUtils", e16, "failed to decypt aes-gcm-128 data. " + e16.getMessage(), new Object[0]);
            return null;
        }
    }
}
