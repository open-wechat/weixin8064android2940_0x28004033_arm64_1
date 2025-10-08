package pc;

import android.security.keystore.KeyInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import javax.crypto.AEADBadTagException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.GCMParameterSpec;
import kotlin.jvm.internal.o;
import ph5.v;

/* loaded from: classes8.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f326511a = new e();

    public final boolean a(SecretKey secretKey) throws InvalidKeySpecException {
        try {
            KeySpec keySpec = SecretKeyFactory.getInstance(secretKey.getAlgorithm(), "AndroidKeyStore").getKeySpec(secretKey, KeyInfo.class);
            o.e(keySpec, "null cannot be cast to non-null type android.security.keystore.KeyInfo");
            return ((KeyInfo) keySpec).isInsideSecureHardware();
        } catch (InvalidKeySpecException unused) {
            m2.e("LiteAppWxPayUtil", "invalid key spec", null);
            return false;
        }
    }

    public final byte[] b(String keyId, byte[] encrypted) throws Exception {
        o.g(keyId, "keyId");
        o.g(encrypted, "encrypted");
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        d(keyStore, keyId);
        Key key = keyStore.getKey(keyId, null);
        o.e(key, "null cannot be cast to non-null type javax.crypto.SecretKey");
        if (!a((SecretKey) key)) {
            throw new a("outside hardware keystore");
        }
        if (encrypted.length < 12) {
            throw new Exception("Encrypted data too short");
        }
        byte[] bArrP = v.p(encrypted, 0, 12);
        byte[] bArrP2 = v.p(encrypted, 12, encrypted.length);
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, key, new GCMParameterSpec(128, bArrP));
            byte[] bArrDoFinal = cipher.doFinal(bArrP2);
            o.f(bArrDoFinal, "doFinal(...)");
            return bArrDoFinal;
        } catch (AEADBadTagException e16) {
            Object[] objArr = new Object[1];
            Throwable cause = e16.getCause();
            objArr[0] = cause != null ? cause.getMessage() : null;
            m2.e("LiteAppWxPayUtil", "decryptData error, invalid encrypted data\uff1a%s", objArr);
            Object[] objArr2 = new Object[1];
            Throwable cause2 = e16.getCause();
            objArr2[0] = cause2 != null ? cause2.getMessage() : null;
            m2.n("LiteAppWxPayUtil", e16, "decryptData error:", objArr2);
            throw e16;
        } catch (Exception e17) {
            m2.e("LiteAppWxPayUtil", "decryptData error: " + e17.getMessage(), null);
            m2.n("LiteAppWxPayUtil", e17, "decryptData error:", e17.getMessage());
            throw e17;
        }
    }

    public final byte[] c(String keyId, byte[] data) throws BadPaddingException, a, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, UnrecoverableKeyException, IOException, InvalidKeyException, KeyStoreException, CertificateException {
        o.g(keyId, "keyId");
        o.g(data, "data");
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        d(keyStore, keyId);
        Key key = keyStore.getKey(keyId, null);
        o.e(key, "null cannot be cast to non-null type javax.crypto.SecretKey");
        if (!a((SecretKey) key)) {
            throw new a("outside hardware keystore");
        }
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, key);
        byte[] iv5 = cipher.getIV();
        byte[] bArrDoFinal = cipher.doFinal(data);
        o.d(iv5);
        o.d(bArrDoFinal);
        return v.w(iv5, bArrDoFinal);
    }

    public final void d(KeyStore keyStore, String str) {
        if (keyStore.containsAlias(str)) {
            return;
        }
        m2.e("LiteAppWxPayUtil", "The keyId is not exist: " + str, null);
        throw new IllegalArgumentException("The KeyId is not exist");
    }
}
