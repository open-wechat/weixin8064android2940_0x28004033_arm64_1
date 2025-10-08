package cj5;

/* loaded from: classes10.dex */
public abstract class v0 {
    public static sj5.g a(sj5.g gVar, String str, boolean z16, String str2, int i16, Object obj) {
        Object next;
        if ((i16 & 4) != 0) {
            z16 = true;
        }
        if ((i16 & 8) != 0) {
            str2 = null;
        }
        if (!gVar.f356878e) {
            String strI = gVar.i();
            kotlin.jvm.internal.o.f(strI, "getIdentifier(...)");
            boolean z17 = false;
            if (wk5.i0.w(strI, str, false) && strI.length() != str.length()) {
                char cCharAt = strI.charAt(str.length());
                if (!('a' <= cCharAt && cCharAt < '{')) {
                    if (str2 != null) {
                        return sj5.g.k(str2.concat(wk5.n0.T(strI, str)));
                    }
                    if (!z16) {
                        return gVar;
                    }
                    String strT = wk5.n0.T(strI, str);
                    if (!(strT.length() == 0) && rk5.a.b(strT, 0, true)) {
                        if (strT.length() == 1 || !rk5.a.b(strT, 1, true)) {
                            if (!(strT.length() == 0)) {
                                char cCharAt2 = strT.charAt(0);
                                if ('A' <= cCharAt2 && cCharAt2 < '[') {
                                    z17 = true;
                                }
                                if (z17) {
                                    char lowerCase = Character.toLowerCase(cCharAt2);
                                    String strSubstring = strT.substring(1);
                                    kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                                    strT = lowerCase + strSubstring;
                                }
                            }
                        } else {
                            ph5.x0 it = wk5.n0.D(strT).iterator();
                            while (true) {
                                if (!((ji5.j) it).f280347f) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                                if (!rk5.a.b(strT, ((Number) next).intValue(), true)) {
                                    break;
                                }
                            }
                            Integer num = (Integer) next;
                            if (num != null) {
                                int iIntValue = num.intValue() - 1;
                                String strSubstring2 = strT.substring(0, iIntValue);
                                kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
                                String strC = rk5.a.c(strSubstring2);
                                String strSubstring3 = strT.substring(iIntValue);
                                kotlin.jvm.internal.o.f(strSubstring3, "substring(...)");
                                strT = strC.concat(strSubstring3);
                            } else {
                                strT = rk5.a.c(strT);
                            }
                        }
                    }
                    if (sj5.g.l(strT)) {
                        return sj5.g.k(strT);
                    }
                }
            }
        }
        return null;
    }
}
