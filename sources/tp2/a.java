package tp2;

import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public abstract class a {
    public static final CharSequence a(String str, int i16) {
        if (str == null || str.length() == 0) {
            return "";
        }
        if (str.length() == 0) {
            return "";
        }
        int i17 = i16 / 2;
        if (i17 <= 0 || str.length() - i17 <= 0) {
            return str;
        }
        StringBuilder sb6 = new StringBuilder();
        String strSubstring = str.substring(0, i17);
        o.f(strSubstring, "substring(...)");
        sb6.append(strSubstring);
        sb6.append("...");
        String strSubstring2 = str.substring(str.length() - i17, str.length());
        o.f(strSubstring2, "substring(...)");
        sb6.append(strSubstring2);
        return sb6.toString();
    }
}
