package xi0;

/* loaded from: classes3.dex */
public final class l {
    public l(kotlin.jvm.internal.i iVar) {
    }

    public static String a(l lVar, int i16, String splitStr, boolean z16, boolean z17, boolean z18, int i17, Object obj) {
        String strValueOf;
        String strValueOf2;
        String strValueOf3;
        if ((i17 & 4) != 0) {
            z16 = true;
        }
        if ((i17 & 8) != 0) {
            z17 = true;
        }
        if ((i17 & 16) != 0) {
            z18 = true;
        }
        lVar.getClass();
        kotlin.jvm.internal.o.g(splitStr, "splitStr");
        int i18 = i16 % 60;
        int i19 = i16 / 60;
        int i26 = i19 % 60;
        int i27 = i19 / 60;
        if (i18 < 10) {
            strValueOf = "0" + i18;
        } else {
            strValueOf = String.valueOf(i18);
        }
        if (i26 < 10) {
            strValueOf2 = "0" + i26;
        } else {
            strValueOf2 = String.valueOf(i26);
        }
        if (i27 < 10) {
            strValueOf3 = "0" + i27;
        } else {
            strValueOf3 = String.valueOf(i27);
        }
        StringBuilder sb6 = new StringBuilder();
        if (z16) {
            sb6.append(strValueOf3 + splitStr);
        }
        if (z17) {
            sb6.append(strValueOf2 + splitStr);
        }
        if (z18) {
            sb6.append(strValueOf);
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public final String b(int i16, String splitStr) {
        kotlin.jvm.internal.o.g(splitStr, "splitStr");
        return i16 < 3600 ? a(this, i16, splitStr, false, false, false, 24, null) : a(this, i16, splitStr, true, false, false, 24, null);
    }
}
