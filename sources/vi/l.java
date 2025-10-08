package vi;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes6.dex */
public class l extends ThreadLocal {
    @Override // java.lang.ThreadLocal
    public Object initialValue() {
        try {
            return MessageDigest.getInstance("SHA-256");
        } catch (NoSuchAlgorithmException e16) {
            throw new RuntimeException("Initialize SHA256-DIGEST failed.", e16);
        }
    }
}
