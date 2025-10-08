package rj;

import android.util.Base64;
import com.tencent.mm.sdk.platformtools.m2;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

/* loaded from: classes6.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public final Cipher f346438a;

    public e(String str) throws InvalidKeySpecException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        try {
            SecretKey secretKeyGenerateSecret = SecretKeyFactory.getInstance("DES").generateSecret(new DESKeySpec(str.getBytes("UTF8")));
            IvParameterSpec ivParameterSpec = new IvParameterSpec("manifest".getBytes("UTF8"));
            Cipher.getInstance("DES/CBC/PKCS5Padding").init(1, secretKeyGenerateSecret, ivParameterSpec);
            Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
            this.f346438a = cipher;
            cipher.init(2, secretKeyGenerateSecret, ivParameterSpec);
        } catch (Exception e16) {
            m2.n("MicroMsg.DESUtil", e16, "", new Object[0]);
        }
    }

    public String a(String str) {
        try {
            return new String(this.f346438a.doFinal(Base64.decode(str, 0)), "UTF8");
        } catch (Exception e16) {
            return "[des]" + str + "|" + e16.toString();
        }
    }
}
