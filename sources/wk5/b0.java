package wk5;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public abstract class b0 extends y {
    public static final String b(String str) throws IOException {
        kotlin.jvm.internal.o.g(str, "<this>");
        List listN = n0.N(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listN) {
            if (true ^ n0.K((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (true) {
            int length = 0;
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            int length2 = str2.length();
            while (true) {
                if (length >= length2) {
                    length = -1;
                    break;
                }
                if (!a.b(str2.charAt(length))) {
                    break;
                }
                length++;
            }
            if (length == -1) {
                length = str2.length();
            }
            arrayList2.add(Integer.valueOf(length));
        }
        Integer num = (Integer) ph5.n0.m0(arrayList2);
        int iIntValue = num != null ? num.intValue() : 0;
        int length3 = str.length() + (listN.size() * 0);
        di5.l a0Var = "".length() == 0 ? z.f393315d : new a0("");
        int iH = ph5.c0.h(listN);
        ArrayList arrayList3 = new ArrayList();
        int i16 = 0;
        for (Object obj2 : listN) {
            int i17 = i16 + 1;
            String str3 = null;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            String str4 = (String) obj2;
            if ((i16 != 0 && i16 != iH) || !n0.K(str4)) {
                kotlin.jvm.internal.o.g(str4, "<this>");
                if (!(iIntValue >= 0)) {
                    throw new IllegalArgumentException(("Requested character count " + iIntValue + " is less than zero.").toString());
                }
                int length4 = str4.length();
                if (iIntValue <= length4) {
                    length4 = iIntValue;
                }
                String strSubstring = str4.substring(length4);
                kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                str3 = (String) a0Var.invoke(strSubstring);
                if (str3 == null) {
                    str3 = str4;
                }
            }
            if (str3 != null) {
                arrayList3.add(str3);
            }
            i16 = i17;
        }
        StringBuilder sb6 = new StringBuilder(length3);
        ph5.n0.d0(arrayList3, sb6, "\n", null, null, 0, null, null, 124, null);
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public static String c(String str, String str2, int i16, Object obj) throws IOException {
        String marginPrefix = (i16 & 1) != 0 ? "|" : str2;
        kotlin.jvm.internal.o.g(str, "<this>");
        kotlin.jvm.internal.o.g(marginPrefix, "marginPrefix");
        if (!(!n0.K(marginPrefix))) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.".toString());
        }
        List listN = n0.N(str);
        int length = str.length() + (listN.size() * 0);
        di5.l a0Var = "".length() == 0 ? z.f393315d : new a0("");
        int iH = ph5.c0.h(listN);
        ArrayList arrayList = new ArrayList();
        int i17 = 0;
        for (Object obj2 : listN) {
            int i18 = i17 + 1;
            String strSubstring = null;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            String str3 = (String) obj2;
            if ((i17 != 0 && i17 != iH) || !n0.K(str3)) {
                int length2 = str3.length();
                int i19 = 0;
                while (true) {
                    if (i19 >= length2) {
                        i19 = -1;
                        break;
                    }
                    if (!a.b(str3.charAt(i19))) {
                        break;
                    }
                    i19++;
                }
                if (i19 != -1 && str3.startsWith(marginPrefix, i19)) {
                    strSubstring = str3.substring(i19 + marginPrefix.length());
                    kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                }
                if (strSubstring == null || (strSubstring = (String) a0Var.invoke(strSubstring)) == null) {
                    strSubstring = str3;
                }
            }
            if (strSubstring != null) {
                arrayList.add(strSubstring);
            }
            i17 = i18;
        }
        StringBuilder sb6 = new StringBuilder(length);
        ph5.n0.d0(arrayList, sb6, "\n", null, null, 0, null, null, 124, null);
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
