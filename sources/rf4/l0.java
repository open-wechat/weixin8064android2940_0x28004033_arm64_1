package rf4;

import android.util.Base64;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;

/* loaded from: classes6.dex */
public class l0 {

    /* renamed from: b, reason: collision with root package name */
    public static l0 f345065b;

    /* renamed from: a, reason: collision with root package name */
    public PublicKey f345066a = null;

    public String a(byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        try {
            this.f345066a = rj.q.a(a3.f181960a, "lbs_rsa_public_key.pem");
            m2.j("MicroMsg.LocationEncrypt", "getPemPublickKeyFromAsset23 done2", null);
            PublicKey publicKey = this.f345066a;
            Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
            cipher.init(1, publicKey);
            return new String(Base64.encode(cipher.doFinal(bArr), 0));
        } catch (Exception e16) {
            m2.e("MicroMsg.LocationEncrypt", "encry publicKey error %s", e16.getMessage());
            return "";
        }
    }
}
