package nm3;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.jvm.internal.o;
import wk5.i0;

/* loaded from: classes8.dex */
public final class l {
    public l(kotlin.jvm.internal.i iVar) {
    }

    public final String a(String input) throws NoSuchAlgorithmException {
        o.g(input, "input");
        if (input.length() > 0) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                o.f(messageDigest, "getInstance(...)");
                messageDigest.update(i0.k(input));
                byte[] bArrDigest = messageDigest.digest();
                StringBuffer stringBuffer = new StringBuffer();
                o.d(bArrDigest);
                for (byte b16 : bArrDigest) {
                    String hexString = Integer.toHexString(b16 & 255);
                    if (hexString.length() == 1) {
                        stringBuffer.append('0');
                    }
                    stringBuffer.append(hexString);
                }
                String string = stringBuffer.toString();
                o.f(string, "toString(...)");
                return string;
            } catch (Exception unused) {
            }
        }
        return "";
    }
}
