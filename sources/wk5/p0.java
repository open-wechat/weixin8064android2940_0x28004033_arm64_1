package wk5;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import ph5.s1;

/* loaded from: classes9.dex */
public abstract class p0 extends o0 {
    public static final List t0(CharSequence charSequence, int i16) {
        kotlin.jvm.internal.o.g(charSequence, "<this>");
        s1.a(i16, i16);
        int length = charSequence.length();
        ArrayList arrayList = new ArrayList((length / i16) + (length % i16 == 0 ? 0 : 1));
        int i17 = 0;
        while (true) {
            if (!(i17 >= 0 && i17 < length)) {
                return arrayList;
            }
            int i18 = i17 + i16;
            CharSequence it = charSequence.subSequence(i17, (i18 < 0 || i18 > length) ? length : i18);
            kotlin.jvm.internal.o.g(it, "it");
            arrayList.add(it.toString());
            i17 = i18;
        }
    }

    public static final char u0(CharSequence charSequence) {
        kotlin.jvm.internal.o.g(charSequence, "<this>");
        if (charSequence.length() == 0) {
            throw new NoSuchElementException("Char sequence is empty.");
        }
        return charSequence.charAt(0);
    }

    public static final Character v0(CharSequence charSequence) {
        kotlin.jvm.internal.o.g(charSequence, "<this>");
        if (charSequence.length() == 0) {
            return null;
        }
        return Character.valueOf(charSequence.charAt(0));
    }

    public static final Character w0(CharSequence charSequence, int i16) {
        kotlin.jvm.internal.o.g(charSequence, "<this>");
        boolean z16 = false;
        if (i16 >= 0 && i16 < charSequence.length()) {
            z16 = true;
        }
        if (z16) {
            return Character.valueOf(charSequence.charAt(i16));
        }
        return null;
    }

    public static final char x0(CharSequence charSequence) {
        kotlin.jvm.internal.o.g(charSequence, "<this>");
        if (charSequence.length() == 0) {
            throw new NoSuchElementException("Char sequence is empty.");
        }
        return charSequence.charAt(n0.E(charSequence));
    }

    public static final String y0(String str, int i16) {
        kotlin.jvm.internal.o.g(str, "<this>");
        if (!(i16 >= 0)) {
            throw new IllegalArgumentException(("Requested character count " + i16 + " is less than zero.").toString());
        }
        int length = str.length();
        if (i16 > length) {
            i16 = length;
        }
        String strSubstring = str.substring(0, i16);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final String z0(String str, int i16) {
        kotlin.jvm.internal.o.g(str, "<this>");
        if (!(i16 >= 0)) {
            throw new IllegalArgumentException(("Requested character count " + i16 + " is less than zero.").toString());
        }
        int length = str.length();
        if (i16 > length) {
            i16 = length;
        }
        String strSubstring = str.substring(length - i16);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        return strSubstring;
    }
}
