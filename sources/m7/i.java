package m7;

import android.text.TextUtils;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes6.dex */
public class i implements c {
    public String a(String str) {
        int iLastIndexOf = str.lastIndexOf(46);
        String strSubstring = (iLastIndexOf == -1 || iLastIndexOf <= str.lastIndexOf(47) || (iLastIndexOf + 2) + 4 <= str.length()) ? "" : str.substring(iLastIndexOf + 1, str.length());
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes());
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b16 : bArrDigest) {
                stringBuffer.append(String.format("%02x", Byte.valueOf(b16)));
            }
            String string = stringBuffer.toString();
            if (TextUtils.isEmpty(strSubstring)) {
                return string;
            }
            return string + "." + strSubstring;
        } catch (NoSuchAlgorithmException e16) {
            throw new IllegalStateException(e16);
        }
    }
}
