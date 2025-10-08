package eo;

import java.io.CharArrayWriter;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.nio.charset.IllegalCharsetNameException;
import java.nio.charset.UnsupportedCharsetException;
import java.security.AccessController;
import java.util.BitSet;

/* loaded from: classes11.dex */
public abstract class r0 {

    /* renamed from: a, reason: collision with root package name */
    public static final BitSet f222346a = new BitSet(256);

    /* renamed from: b, reason: collision with root package name */
    public static final String f222347b;

    static {
        for (int i16 = 97; i16 <= 122; i16++) {
            f222346a.set(i16);
        }
        for (int i17 = 65; i17 <= 90; i17++) {
            f222346a.set(i17);
        }
        for (int i18 = 48; i18 <= 57; i18++) {
            f222346a.set(i18);
        }
        BitSet bitSet = f222346a;
        bitSet.set(45);
        bitSet.set(95);
        bitSet.set(46);
        bitSet.set(42);
        f222347b = (String) AccessController.doPrivileged(new u("file.encoding"));
    }

    public static String a(String str) {
        try {
            return b(str, f222347b);
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    public static String b(String str, String str2) throws UnsupportedEncodingException {
        int i16;
        char cCharAt;
        StringBuffer stringBuffer = new StringBuffer(str.length());
        CharArrayWriter charArrayWriter = new CharArrayWriter();
        if (str2 == null) {
            throw new NullPointerException("charsetName");
        }
        try {
            Charset charsetForName = Charset.forName(str2);
            int i17 = 0;
            boolean z16 = false;
            while (i17 < str.length()) {
                char cCharAt2 = str.charAt(i17);
                BitSet bitSet = f222346a;
                if (bitSet.get(cCharAt2)) {
                    if (cCharAt2 == ' ') {
                        z16 = true;
                    }
                    stringBuffer.append(cCharAt2);
                    i17++;
                } else {
                    do {
                        charArrayWriter.write(cCharAt2);
                        if (cCharAt2 >= '\ud800' && cCharAt2 <= '\udbff' && (i16 = i17 + 1) < str.length() && (cCharAt = str.charAt(i16)) >= '\udc00' && cCharAt <= '\udfff') {
                            charArrayWriter.write(cCharAt);
                            i17 = i16;
                        }
                        i17++;
                        if (i17 >= str.length()) {
                            break;
                        }
                        cCharAt2 = str.charAt(i17);
                    } while (!bitSet.get(cCharAt2));
                    charArrayWriter.flush();
                    String str3 = new String(charArrayWriter.toCharArray());
                    byte[] bytes = str3.getBytes(charsetForName);
                    if (bytes == null) {
                        bytes = str3.getBytes();
                    }
                    for (int i18 = 0; i18 < bytes.length; i18++) {
                        stringBuffer.append('%');
                        char cForDigit = Character.forDigit((bytes[i18] >> 4) & 15, 16);
                        if (Character.isLetter(cForDigit)) {
                            cForDigit = (char) (cForDigit - ' ');
                        }
                        stringBuffer.append(cForDigit);
                        char cForDigit2 = Character.forDigit(bytes[i18] & 15, 16);
                        if (Character.isLetter(cForDigit2)) {
                            cForDigit2 = (char) (cForDigit2 - ' ');
                        }
                        stringBuffer.append(cForDigit2);
                    }
                    charArrayWriter.reset();
                    z16 = true;
                }
            }
            return z16 ? stringBuffer.toString() : str;
        } catch (IllegalCharsetNameException unused) {
            throw new UnsupportedEncodingException(str2);
        } catch (UnsupportedCharsetException unused2) {
            throw new UnsupportedEncodingException(str2);
        }
    }
}
