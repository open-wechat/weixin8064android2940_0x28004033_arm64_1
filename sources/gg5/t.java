package gg5;

import android.util.Base64;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;

/* loaded from: classes8.dex */
public abstract class t {
    public static boolean a(String str, String str2, String str3) {
        try {
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(Base64.decode(str3, 0)));
            Signature signature = Signature.getInstance("SHA1withECDSA");
            signature.initVerify(publicKeyGeneratePublic);
            byte[] bArrDecode = Base64.decode(str2, 0);
            signature.update(str.getBytes());
            return signature.verify(bArrDecode);
        } catch (Throwable th6) {
            w3.c("ECCUtil", "verify failed " + th6.getMessage());
            return false;
        }
    }
}
