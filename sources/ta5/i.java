package ta5;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.HashMap;

/* loaded from: classes11.dex */
public abstract class i {

    /* renamed from: a */
    public static final Character f362883a = '&';

    /* renamed from: b */
    public static final Character f362884b = '\'';

    /* renamed from: c */
    public static final Character f362885c = '!';

    /* renamed from: d */
    public static final Character f362886d = '=';

    /* renamed from: e */
    public static final Character f362887e = '>';

    /* renamed from: f */
    public static final Character f362888f = '<';

    /* renamed from: g */
    public static final Character f362889g = '?';

    /* renamed from: h */
    public static final Character f362890h = '\"';

    /* renamed from: i */
    public static final Character f362891i = '/';

    public static String a(String str) {
        StringBuilder sb6 = new StringBuilder(str.length());
        int length = str.length();
        int iCharCount = 0;
        while (true) {
            boolean z16 = true;
            if (!(iCharCount < length)) {
                return sb6.toString();
            }
            int iCodePointAt = str.codePointAt(iCharCount);
            iCharCount += Character.charCount(iCodePointAt);
            int iIntValue = Integer.valueOf(iCodePointAt).intValue();
            if (iIntValue == 34) {
                sb6.append("&quot;");
            } else if (iIntValue == 60) {
                sb6.append("&lt;");
            } else if (iIntValue == 62) {
                sb6.append("&gt;");
            } else if (iIntValue == 38) {
                sb6.append("&amp;");
            } else if (iIntValue != 39) {
                if ((!Character.isISOControl(iIntValue) || iIntValue == 9 || iIntValue == 10 || iIntValue == 13) && ((iIntValue >= 32 && iIntValue <= 55295) || ((iIntValue >= 57344 && iIntValue <= 65533) || (iIntValue >= 65536 && iIntValue <= 1114111)))) {
                    z16 = false;
                }
                if (z16) {
                    sb6.append("&#x");
                    sb6.append(Integer.toHexString(iIntValue));
                    sb6.append(';');
                } else {
                    sb6.appendCodePoint(iIntValue);
                }
            } else {
                sb6.append("&apos;");
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:373:0x0195, code lost:
    
        r13 = r17.h();
     */
    /* JADX WARN: Code restructure failed: missing block: B:374:0x019b, code lost:
    
        if ((r13 instanceof java.lang.String) == false) goto L495;
     */
    /* JADX WARN: Code restructure failed: missing block: B:376:0x019f, code lost:
    
        if (r20.f362895c == false) goto L382;
     */
    /* JADX WARN: Code restructure failed: missing block: B:378:0x01a8, code lost:
    
        if ("xsi:nil".equals(r14) == false) goto L382;
     */
    /* JADX WARN: Code restructure failed: missing block: B:380:0x01b1, code lost:
    
        if (java.lang.Boolean.parseBoolean((java.lang.String) r13) == false) goto L382;
     */
    /* JADX WARN: Code restructure failed: missing block: B:381:0x01b3, code lost:
    
        r12 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:382:0x01b5, code lost:
    
        r15 = r20.f362896d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:383:0x01b7, code lost:
    
        if (r15 == null) goto L389;
     */
    /* JADX WARN: Code restructure failed: missing block: B:385:0x01bd, code lost:
    
        if (r15.isEmpty() != false) goto L389;
     */
    /* JADX WARN: Code restructure failed: missing block: B:387:0x01c6, code lost:
    
        if ("xsi:type".equals(r14) == false) goto L389;
     */
    /* JADX WARN: Code restructure failed: missing block: B:388:0x01c8, code lost:
    
        s.e.a(r15.get(r13));
     */
    /* JADX WARN: Code restructure failed: missing block: B:389:0x01d0, code lost:
    
        if (r12 != false) goto L499;
     */
    /* JADX WARN: Code restructure failed: missing block: B:390:0x01d2, code lost:
    
        r10 = "__attr__" + r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:391:0x01e0, code lost:
    
        if (r20.f362893a == false) goto L393;
     */
    /* JADX WARN: Code restructure failed: missing block: B:392:0x01e2, code lost:
    
        r13 = (java.lang.String) r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:393:0x01e5, code lost:
    
        r13 = d((java.lang.String) r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:394:0x01eb, code lost:
    
        r2.a(r10, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:397:0x01f7, code lost:
    
        throw r17.f("Missing value");
     */
    /* JADX WARN: Removed duplicated region for block: B:334:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x010b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:482:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean b(ta5.k r17, ta5.e r18, java.lang.String r19, ta5.j r20) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 770
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ta5.i.b(ta5.k, ta5.e, java.lang.String, ta5.j):boolean");
    }

    public static Number c(String str) throws NumberFormatException {
        char cCharAt = str.charAt(0);
        if ((cCharAt < '0' || cCharAt > '9') && cCharAt != '-') {
            throw new NumberFormatException("val [" + str + "] is not a valid number.");
        }
        if (str.indexOf(46) > -1 || str.indexOf(101) > -1 || str.indexOf(69) > -1 || "-0".equals(str)) {
            try {
                try {
                    BigDecimal bigDecimal = new BigDecimal(str);
                    return (cCharAt == '-' && BigDecimal.ZERO.compareTo(bigDecimal) == 0) ? Double.valueOf(-0.0d) : bigDecimal;
                } catch (NumberFormatException unused) {
                    Double dValueOf = Double.valueOf(str);
                    if (!dValueOf.isNaN() && !dValueOf.isInfinite()) {
                        return dValueOf;
                    }
                    throw new NumberFormatException("val [" + str + "] is not a valid number.");
                }
            } catch (NumberFormatException unused2) {
                throw new NumberFormatException("val [" + str + "] is not a valid number.");
            }
        }
        if (cCharAt == '0' && str.length() > 1) {
            char cCharAt2 = str.charAt(1);
            if (cCharAt2 >= '0' && cCharAt2 <= '9') {
                throw new NumberFormatException("val [" + str + "] is not a valid number.");
            }
        } else if (cCharAt == '-' && str.length() > 2) {
            char cCharAt3 = str.charAt(1);
            char cCharAt4 = str.charAt(2);
            if (cCharAt3 == '0' && cCharAt4 >= '0' && cCharAt4 <= '9') {
                throw new NumberFormatException("val [" + str + "] is not a valid number.");
            }
        }
        BigInteger bigInteger = new BigInteger(str);
        return bigInteger.bitLength() <= 31 ? Integer.valueOf(bigInteger.intValue()) : bigInteger.bitLength() <= 63 ? Long.valueOf(bigInteger.longValue()) : bigInteger;
    }

    public static Object d(String str) {
        if ("".equals(str)) {
            return str;
        }
        if ("true".equalsIgnoreCase(str)) {
            return Boolean.TRUE;
        }
        if ("false".equalsIgnoreCase(str)) {
            return Boolean.FALSE;
        }
        if ("null".equalsIgnoreCase(str)) {
            return e.f362873c;
        }
        char cCharAt = str.charAt(0);
        if ((cCharAt < '0' || cCharAt > '9') && cCharAt != '-') {
            return str;
        }
        try {
            return c(str);
        } catch (Exception unused) {
            return str;
        }
    }

    public static String e(Object obj, String str, j jVar) {
        char c16;
        StringBuilder sb6 = new StringBuilder();
        if (!(obj instanceof e)) {
            if (obj != null && ((obj instanceof a) || obj.getClass().isArray())) {
                a aVar = obj.getClass().isArray() ? new a(obj) : (a) obj;
                int size = aVar.f362871d.size();
                for (int i16 = 0; i16 < size; i16++) {
                    sb6.append(e(aVar.e(i16), str == null ? "__array__" : str, jVar));
                }
                return sb6.toString();
            }
            String strA = obj == null ? "null" : a(obj.toString());
            if (str == null) {
                return "\"" + strA + "\"";
            }
            if (strA.length() == 0) {
                return "<" + str + "/>";
            }
            return "<" + str + ">" + strA + "</" + str + ">";
        }
        e eVar = (e) obj;
        char c17 = '<';
        if (str != null) {
            sb6.append('<');
            sb6.append(str);
            for (String str2 : ((HashMap) eVar.f362874a).keySet()) {
                if (str2.startsWith("__attr__")) {
                    String strSubstring = str2.substring(8);
                    Object objD = eVar.d(str2);
                    if (objD == null) {
                        objD = "";
                    }
                    sb6.append(" ");
                    sb6.append(strSubstring);
                    sb6.append(f362886d);
                    sb6.append(" \"");
                    sb6.append(a(objD.toString()));
                    sb6.append("\"");
                }
            }
            sb6.append('>');
        }
        for (String str3 : ((HashMap) eVar.f362874a).keySet()) {
            if (!str3.startsWith("__attr__")) {
                Object objD2 = eVar.d(str3);
                if (objD2 == null) {
                    objD2 = "";
                } else if (objD2.getClass().isArray()) {
                    objD2 = new a(objD2);
                }
                if (str3.equals(jVar.f362894b)) {
                    if (objD2 instanceof a) {
                        a aVar2 = (a) objD2;
                        int size2 = aVar2.f362871d.size();
                        for (int i17 = 0; i17 < size2; i17++) {
                            if (i17 > 0) {
                                sb6.append('\n');
                            }
                            sb6.append(a(aVar2.e(i17).toString()));
                        }
                    } else {
                        sb6.append(a(objD2.toString()));
                    }
                } else if (objD2 instanceof a) {
                    a aVar3 = (a) objD2;
                    int size3 = aVar3.f362871d.size();
                    int i18 = 0;
                    while (i18 < size3) {
                        Object objE = aVar3.e(i18);
                        if (objE instanceof a) {
                            sb6.append(c17);
                            sb6.append(str3);
                            sb6.append('>');
                            sb6.append(e(objE, null, jVar));
                            sb6.append("</");
                            sb6.append(str3);
                            sb6.append('>');
                        } else {
                            sb6.append(e(objE, str3, jVar));
                        }
                        i18++;
                        c17 = '<';
                    }
                } else {
                    if ("".equals(objD2)) {
                        c16 = '<';
                        sb6.append('<');
                        sb6.append(str3);
                        sb6.append("/>");
                    } else {
                        c16 = '<';
                        sb6.append(e(objD2, str3, jVar));
                    }
                    c17 = c16;
                }
                c16 = '<';
                c17 = c16;
            }
        }
        if (str != null) {
            sb6.append("</");
            sb6.append(str);
            sb6.append('>');
        }
        return sb6.toString();
    }
}
