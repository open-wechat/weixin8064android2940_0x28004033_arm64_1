package fh4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.vfs.w6;
import java.io.File;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes8.dex */
public class c extends b {

    /* renamed from: a, reason: collision with root package name */
    public byte[] f229381a;

    /* renamed from: b, reason: collision with root package name */
    public byte[] f229382b;

    /* renamed from: c, reason: collision with root package name */
    public byte[] f229383c;

    @Override // fh4.b
    public List a() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(10001);
        arrayList.add(10002);
        return arrayList;
    }

    @Override // fh4.b
    public byte[] b(int i16, byte[] bArr) throws BadPaddingException, InvalidKeySpecException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        if (i16 == 10001) {
            m2.j("MicroMsg.Wear.HttpAuthServer", "request public key", null);
            if (this.f229382b == null || this.f229381a == null || this.f229383c == null) {
                m2.j("MicroMsg.Wear.HttpAuthServer", "try to reload all key", null);
                try {
                    g();
                } catch (Exception e16) {
                    m2.n("MicroMsg.Wear.HttpAuthServer", e16, "loadAllKey", new Object[0]);
                }
            }
            Object[] objArr = new Object[3];
            objArr[0] = Boolean.valueOf(this.f229382b != null);
            objArr[1] = Boolean.valueOf(this.f229381a != null);
            objArr[2] = Boolean.valueOf(this.f229383c != null);
            m2.j("MicroMsg.Wear.HttpAuthServer", "publicKey %s privateKey %s sessionKey %s", objArr);
            return this.f229382b;
        }
        if (i16 == 10002) {
            try {
                PKCS8EncodedKeySpec pKCS8EncodedKeySpec = new PKCS8EncodedKeySpec(this.f229381a);
                KeyFactory keyFactory = KeyFactory.getInstance("RSA");
                PrivateKey privateKeyGeneratePrivate = keyFactory.generatePrivate(pKCS8EncodedKeySpec);
                Cipher cipher = Cipher.getInstance(keyFactory.getAlgorithm());
                cipher.init(2, privateKeyGeneratePrivate);
                byte[] bArrDoFinal = cipher.doFinal(bArr);
                byte[] bArr2 = this.f229383c;
                SecretKeySpec secretKeySpec = new SecretKeySpec(bArrDoFinal, "AES");
                Cipher cipher2 = Cipher.getInstance("AES/ECB/PKCS5Padding");
                cipher2.init(1, secretKeySpec);
                byte[] bArrDoFinal2 = cipher2.doFinal(bArr2);
                m2.j("MicroMsg.Wear.HttpAuthServer", "funid %d, randomKey=%s", Integer.valueOf(i16), z2.b(bArrDoFinal));
                return bArrDoFinal2;
            } catch (Exception e17) {
                m2.n("MicroMsg.Wear.HttpAuthServer", e17, "sessionKey resp error", new Object[0]);
            }
        }
        return null;
    }

    public byte[] f() {
        if (this.f229382b == null || this.f229381a == null || this.f229383c == null) {
            m2.j("MicroMsg.Wear.HttpAuthServer", "try to reload all key", null);
            try {
                g();
            } catch (Exception e16) {
                m2.n("MicroMsg.Wear.HttpAuthServer", e16, "loadAllKey", new Object[0]);
            }
            Object[] objArr = new Object[3];
            objArr[0] = Boolean.valueOf(this.f229382b != null);
            objArr[1] = Boolean.valueOf(this.f229381a != null);
            objArr[2] = Boolean.valueOf(this.f229383c != null);
            m2.j("MicroMsg.Wear.HttpAuthServer", "publicKey %s privateKey %s sessionKey %s", objArr);
        }
        return this.f229383c;
    }

    public void g() throws NoSuchAlgorithmException {
        File file = new File(vj0.b.h(), "wear/key");
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, "private.key");
        File file3 = new File(file, "public.key");
        File file4 = new File(file, "session.key");
        byte[] encoded = null;
        if (file2.exists() && file3.exists() && file4.exists()) {
            m2.j("MicroMsg.Wear.HttpAuthServer", "use old keys", null);
            this.f229382b = w6.O(file3.getAbsolutePath(), 0, Integer.MAX_VALUE);
            this.f229381a = w6.O(file2.getAbsolutePath(), 0, Integer.MAX_VALUE);
            this.f229383c = w6.O(file4.getAbsolutePath(), 0, Integer.MAX_VALUE);
        } else {
            m2.j("MicroMsg.Wear.HttpAuthServer", "recreate keys", null);
            file2.delete();
            file3.delete();
            file4.delete();
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
            keyPairGenerator.initialize(1024);
            KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
            RSAPublicKey rSAPublicKey = (RSAPublicKey) keyPairGenerateKeyPair.getPublic();
            RSAPrivateKey rSAPrivateKey = (RSAPrivateKey) keyPairGenerateKeyPair.getPrivate();
            HashMap map = new HashMap(2);
            map.put("RSAPublicKey", rSAPublicKey);
            map.put("RSAPrivateKey", rSAPrivateKey);
            RSAPrivateKey rSAPrivateKey2 = (RSAPrivateKey) map.get("RSAPrivateKey");
            this.f229382b = ((RSAPublicKey) map.get("RSAPublicKey")).getEncoded();
            this.f229381a = rSAPrivateKey2.getEncoded();
            try {
                KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
                keyGenerator.init(128);
                encoded = keyGenerator.generateKey().getEncoded();
            } catch (NoSuchAlgorithmException unused) {
            }
            this.f229383c = encoded;
            String absolutePath = file2.getAbsolutePath();
            byte[] bArr = this.f229381a;
            w6.T(absolutePath, bArr, 0, bArr.length);
            String absolutePath2 = file3.getAbsolutePath();
            byte[] bArr2 = this.f229382b;
            w6.T(absolutePath2, bArr2, 0, bArr2.length);
            String absolutePath3 = file4.getAbsolutePath();
            byte[] bArr3 = this.f229383c;
            w6.T(absolutePath3, bArr3, 0, bArr3.length);
        }
        m2.j("MicroMsg.Wear.HttpAuthServer", "publicKey=%s privateKey=%s sessionKey=%s", z2.b(this.f229382b), z2.b(this.f229381a), z2.b(this.f229383c));
    }
}
