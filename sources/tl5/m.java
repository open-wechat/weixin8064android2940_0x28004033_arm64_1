package tl5;

import java.net.ProtocolException;
import pl5.r0;

/* loaded from: classes11.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final r0 f365750a;

    /* renamed from: b, reason: collision with root package name */
    public final int f365751b;

    /* renamed from: c, reason: collision with root package name */
    public final String f365752c;

    public m(r0 r0Var, int i16, String str) {
        this.f365750a = r0Var;
        this.f365751b = i16;
        this.f365752c = str;
    }

    public static m a(String str) throws ProtocolException, NumberFormatException {
        int i16;
        String strSubstring;
        boolean zStartsWith = str.startsWith("HTTP/1.");
        r0 r0Var = r0.HTTP_1_0;
        if (zStartsWith) {
            i16 = 9;
            if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            int iCharAt = str.charAt(7) - '0';
            if (iCharAt != 0) {
                if (iCharAt != 1) {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                r0Var = r0.HTTP_1_1;
            }
        } else {
            if (!str.startsWith("ICY ")) {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            i16 = 4;
        }
        int i17 = i16 + 3;
        if (str.length() < i17) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
        try {
            int i18 = Integer.parseInt(str.substring(i16, i17));
            if (str.length() <= i17) {
                strSubstring = "";
            } else {
                if (str.charAt(i17) != ' ') {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                strSubstring = str.substring(i16 + 4);
            }
            return new m(r0Var, i18, strSubstring);
        } catch (NumberFormatException unused) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f365750a == r0.HTTP_1_0 ? "HTTP/1.0" : "HTTP/1.1");
        sb6.append(' ');
        sb6.append(this.f365751b);
        String str = this.f365752c;
        if (str != null) {
            sb6.append(' ');
            sb6.append(str);
        }
        return sb6.toString();
    }
}
