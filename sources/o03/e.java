package o03;

import android.security.keystore.KeyGenParameterSpec;
import com.google.android.gms.common.util.AndroidUtilsLight;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import ji5.k;
import ji5.p;
import kotlin.jvm.internal.o;
import oh5.j;
import wk5.n0;

/* loaded from: classes8.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f315871a = new e();

    public final byte[] a(String keyId, byte[] encrypted, String algorithm) throws Exception {
        o.g(keyId, "keyId");
        o.g(encrypted, "encrypted");
        o.g(algorithm, "algorithm");
        b bVarA = b.f315865f.a(algorithm);
        if (bVarA == null) {
            throw new IllegalArgumentException("Unsupported algorithm: ".concat(algorithm));
        }
        int iOrdinal = bVarA.ordinal();
        String str = bVarA.f315868d;
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal != 4) {
                throw new IllegalArgumentException("Unsupported algorithm: ".concat(algorithm));
            }
            if (encrypted.length <= 12) {
                throw new IllegalArgumentException("Invalid encrypted data: too short");
            }
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            Key key = keyStore.getKey(keyId, null);
            o.e(key, "null cannot be cast to non-null type javax.crypto.SecretKey");
            byte[] bArr = new byte[12];
            System.arraycopy(encrypted, 0, bArr, 0, 12);
            int length = encrypted.length - 12;
            byte[] bArr2 = new byte[length];
            System.arraycopy(encrypted, 12, bArr2, 0, length);
            Cipher cipher = Cipher.getInstance(str);
            cipher.init(2, (SecretKey) key, new GCMParameterSpec(128, bArr));
            byte[] bArrDoFinal = cipher.doFinal(bArr2);
            o.d(bArrDoFinal);
            return bArrDoFinal;
        }
        try {
            KeyStore keyStore2 = KeyStore.getInstance("AndroidKeyStore");
            keyStore2.load(null);
            c(keyStore2, keyId);
            Key key2 = keyStore2.getKey(keyId, null);
            PrivateKey privateKey = key2 instanceof PrivateKey ? (PrivateKey) key2 : null;
            if (privateKey == null) {
                throw new IllegalStateException("Private key not found for keyId: ".concat(keyId));
            }
            Cipher cipher2 = o.b(str, "RSA/ECB/OAEPWithSHA-256AndMGF1Padding") ? Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding") : Cipher.getInstance("RSA/ECB/PKCS1Padding");
            if (o.b(str, "RSA/ECB/OAEPWithSHA-256AndMGF1Padding")) {
                cipher2.init(2, privateKey, new OAEPParameterSpec("SHA-256", "MGF1", new MGF1ParameterSpec("SHA-1"), PSource.PSpecified.DEFAULT));
            } else {
                cipher2.init(2, privateKey);
            }
            if (encrypted.length == 256) {
                byte[] bArrDoFinal2 = cipher2.doFinal(encrypted);
                o.f(bArrDoFinal2, "doFinal(...)");
                return bArrDoFinal2;
            }
            throw new IllegalArgumentException("Invalid encrypted data size: " + encrypted.length + " bytes. Expected: 256 bytes");
        } catch (Exception e16) {
            m2.e("LiteAppSecureUtil", "rsaDecrypt error: " + e16.getClass().getSimpleName() + ": " + e16.getMessage(), null);
            throw e16;
        }
    }

    public final byte[] b(String keyId, byte[] data, String algorithm) throws Exception {
        o.g(keyId, "keyId");
        o.g(data, "data");
        o.g(algorithm, "algorithm");
        b bVarA = b.f315865f.a(algorithm);
        if (bVarA == null) {
            throw new IllegalArgumentException("Unsupported algorithm: ".concat(algorithm));
        }
        int iOrdinal = bVarA.ordinal();
        String str = bVarA.f315868d;
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal != 4) {
                throw new IllegalArgumentException("Unsupported algorithm: ".concat(algorithm));
            }
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            Key key = keyStore.getKey(keyId, null);
            o.e(key, "null cannot be cast to non-null type javax.crypto.SecretKey");
            Cipher cipher = Cipher.getInstance(str);
            cipher.init(1, (SecretKey) key);
            byte[] iv5 = cipher.getIV();
            byte[] bArrDoFinal = cipher.doFinal(data);
            byte[] bArr = new byte[iv5.length + bArrDoFinal.length];
            System.arraycopy(iv5, 0, bArr, 0, iv5.length);
            System.arraycopy(bArrDoFinal, 0, bArr, iv5.length, bArrDoFinal.length);
            return bArr;
        }
        try {
            KeyStore keyStore2 = KeyStore.getInstance("AndroidKeyStore");
            keyStore2.load(null);
            c(keyStore2, keyId);
            PublicKey publicKey = keyStore2.getCertificate(keyId).getPublicKey();
            Cipher cipher2 = Cipher.getInstance(str);
            if (o.b(str, "RSA/ECB/OAEPWithSHA-256AndMGF1Padding")) {
                cipher2.init(1, publicKey, new OAEPParameterSpec("SHA-256", "MGF1", new MGF1ParameterSpec("SHA-1"), PSource.PSpecified.DEFAULT));
            } else {
                cipher2.init(1, publicKey);
            }
            int i16 = o.b(str, "RSA/ECB/OAEPWithSHA-256AndMGF1Padding") ? 190 : 245;
            if (data.length <= i16) {
                byte[] bArrDoFinal2 = cipher2.doFinal(data);
                o.f(bArrDoFinal2, "doFinal(...)");
                return bArrDoFinal2;
            }
            throw new IllegalArgumentException("Input data too long: " + data.length + " bytes. Maximum allowed: " + i16 + " bytes");
        } catch (Exception e16) {
            m2.e("LiteAppSecureUtil", "rsaEncrypt error: ", e16);
            throw e16;
        }
    }

    public final void c(KeyStore keyStore, String str) throws Exception {
        if (keyStore.containsAlias(str)) {
            return;
        }
        m2.e("LiteAppSecureUtil", "the KeyId is not exist: " + str, null);
        throw new Exception("the KeyId is not exist: " + str);
    }

    public final String d(String algorithm, int i16) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        o.g(algorithm, "algorithm");
        String strE = e(algorithm);
        a aVar = b.f315865f;
        if (o.b(algorithm, "AES-GCM")) {
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
            KeyGenParameterSpec.Builder randomizedEncryptionRequired = new KeyGenParameterSpec.Builder(strE, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(i16).setRandomizedEncryptionRequired(true);
            o.f(randomizedEncryptionRequired, "setRandomizedEncryptionRequired(...)");
            keyGenerator.init(randomizedEncryptionRequired.build());
            keyGenerator.generateKey();
            return strE;
        }
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
        KeyGenParameterSpec.Builder digests = new KeyGenParameterSpec.Builder(strE, 15).setKeySize(i16).setDigests("SHA-256", AndroidUtilsLight.DIGEST_ALGORITHM_SHA512);
        o.f(digests, "setDigests(...)");
        b bVarA = b.f315865f.a(algorithm);
        int i17 = bVarA == null ? -1 : d.f315870a[bVarA.ordinal()];
        if (i17 == -1) {
            digests.setEncryptionPaddings("PKCS1Padding");
            digests.setSignaturePaddings("PKCS1");
        } else if (i17 == 1) {
            digests.setEncryptionPaddings("PKCS1Padding");
        } else if (i17 == 2) {
            digests.setEncryptionPaddings("OAEPPadding");
        } else if (i17 == 3) {
            digests.setEncryptionPaddings("NoPadding");
            digests.setBlockModes("GCM");
        } else if (i17 == 4) {
            digests.setSignaturePaddings("PKCS1");
        } else if (i17 == 5) {
            digests.setSignaturePaddings("PSS");
        }
        KeyGenParameterSpec keyGenParameterSpecBuild = digests.build();
        o.f(keyGenParameterSpecBuild, "build(...)");
        keyPairGenerator.initialize(keyGenParameterSpecBuild);
        keyPairGenerator.generateKeyPair();
        return strE;
    }

    public final String e(String str) {
        return "key_" + str + '_' + System.currentTimeMillis() + '_' + n0.O(String.valueOf(p.i(new k(0, 999999), hi5.e.f262034d)), 6, '0');
    }

    public final byte[] f(String keyId, String algorithm) throws Exception {
        o.g(keyId, "keyId");
        o.g(algorithm, "algorithm");
        b bVarA = b.f315865f.a(algorithm);
        if (bVarA == null) {
            throw new IllegalArgumentException("Unsupported algorithm: ".concat(algorithm));
        }
        int iOrdinal = bVarA.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1) {
            throw new IllegalArgumentException("Unsupported algorithm: ".concat(algorithm));
        }
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            c(keyStore, keyId);
            byte[] encoded = keyStore.getCertificate(keyId).getPublicKey().getEncoded();
            o.f(encoded, "getEncoded(...)");
            return encoded;
        } catch (Exception e16) {
            m2.e("LiteAppSecureUtil", "rsaGetPublicKey error, error=" + e16.getMessage(), null);
            throw e16;
        }
    }

    public final String g(byte[] publicKeyBytes, byte[] privateKeyBytes, byte[] certificateBytes, String algorithm) throws InvalidKeySpecException, NoSuchAlgorithmException, IOException, CertificateException, KeyStoreException {
        o.g(publicKeyBytes, "publicKeyBytes");
        o.g(privateKeyBytes, "privateKeyBytes");
        o.g(certificateBytes, "certificateBytes");
        o.g(algorithm, "algorithm");
        try {
            KeyFactory keyFactory = KeyFactory.getInstance(algorithm);
            PKCS8EncodedKeySpec pKCS8EncodedKeySpec = new PKCS8EncodedKeySpec(privateKeyBytes);
            PublicKey publicKeyGeneratePublic = keyFactory.generatePublic(new X509EncodedKeySpec(publicKeyBytes));
            Certificate certificateGenerateCertificate = CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(certificateBytes));
            o.e(certificateGenerateCertificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            X509Certificate x509Certificate = (X509Certificate) certificateGenerateCertificate;
            if (!Arrays.equals(x509Certificate.getPublicKey().getEncoded(), publicKeyGeneratePublic.getEncoded())) {
                throw new RuntimeException("Certificate's public key does not match the provided public key");
            }
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            String strE = e(algorithm);
            keyStore.setKeyEntry(strE, keyFactory.generatePrivate(pKCS8EncodedKeySpec), null, new X509Certificate[]{x509Certificate});
            return strE;
        } catch (Exception e16) {
            throw new RuntimeException("Invalid key format: " + e16.getMessage());
        }
    }

    public final byte[] h(String keyId, byte[] data, String algorithm) throws Exception {
        o.g(keyId, "keyId");
        o.g(data, "data");
        o.g(algorithm, "algorithm");
        b bVarA = b.f315865f.a(algorithm);
        if (bVarA == null) {
            throw new IllegalArgumentException("Unsupported algorithm: ".concat(algorithm));
        }
        int iOrdinal = bVarA.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            throw new IllegalArgumentException("Unsupported algorithm: ".concat(algorithm));
        }
        if (iOrdinal != 2 && iOrdinal != 3) {
            if (iOrdinal != 4) {
                throw new j();
            }
            throw new IllegalArgumentException("Unsupported algorithm: ".concat(algorithm));
        }
        String str = bVarA.f315868d;
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            c(keyStore, keyId);
            Key key = keyStore.getKey(keyId, null);
            o.e(key, "null cannot be cast to non-null type java.security.PrivateKey");
            Signature signature = Signature.getInstance(str);
            signature.initSign((PrivateKey) key);
            signature.update(data);
            byte[] bArrSign = signature.sign();
            o.f(bArrSign, "sign(...)");
            return bArrSign;
        } catch (Exception e16) {
            m2.e("LiteAppSecureUtil", "rsaSign error: ", e16);
            throw e16;
        }
    }

    public final boolean i(String keyId, byte[] data, byte[] signature, String algorithm) throws Exception {
        o.g(keyId, "keyId");
        o.g(data, "data");
        o.g(signature, "signature");
        o.g(algorithm, "algorithm");
        b bVarA = b.f315865f.a(algorithm);
        if (bVarA == null) {
            throw new IllegalArgumentException("Unsupported algorithm: ".concat(algorithm));
        }
        int iOrdinal = bVarA.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            throw new IllegalArgumentException("Unsupported algorithm: ".concat(algorithm));
        }
        if (iOrdinal != 2 && iOrdinal != 3) {
            if (iOrdinal != 4) {
                throw new j();
            }
            throw new IllegalArgumentException("Unsupported algorithm: ".concat(algorithm));
        }
        String str = bVarA.f315868d;
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            c(keyStore, keyId);
            PublicKey publicKey = keyStore.getCertificate(keyId).getPublicKey();
            Signature signature2 = Signature.getInstance(str);
            signature2.initVerify(publicKey);
            signature2.update(data);
            return signature2.verify(signature);
        } catch (Exception e16) {
            m2.e("LiteAppSecureUtil", "rsaVerify error: ", e16);
            throw e16;
        }
    }
}
