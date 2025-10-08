package ne;

import java.util.List;

/* loaded from: classes8.dex */
public final class b2 {
    public b2(kotlin.jvm.internal.i iVar) {
    }

    public final c2 a(String value) {
        kotlin.jvm.internal.o.g(value, "value");
        int length = value.length();
        int length2 = value.length() - 1;
        if (length2 >= 0) {
            while (true) {
                int i16 = length2 - 1;
                if (Character.isDigit(value.charAt(length2))) {
                    length = Math.min(length2 + 1, value.length());
                    break;
                }
                if (i16 < 0) {
                    break;
                }
                length2 = i16;
            }
        }
        String strSubstring = value.substring(0, length);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        int[] iArr = {0, 0, 0};
        List listA0 = wk5.n0.a0(strSubstring, new char[]{'.'}, false, 0, 6, null);
        for (int i17 = 0; i17 < 3; i17++) {
            iArr[i17] = Integer.parseInt((String) listA0.get(i17));
        }
        return new c2(iArr);
    }
}
