package j7;

/* loaded from: classes14.dex */
public class f extends p3 {
    public f(String str) {
        super(str.replaceAll("(?s)/\\*.*?\\*/", ""));
    }

    public final int r(int i16) {
        if (i16 >= 48 && i16 <= 57) {
            return i16 - 48;
        }
        int i17 = 65;
        if (i16 < 65 || i16 > 70) {
            i17 = 97;
            if (i16 < 97 || i16 > 102) {
                return -1;
            }
        }
        return (i16 - i17) + 10;
    }

    public String s() {
        int iR;
        if (f()) {
            return null;
        }
        char cCharAt = this.f277913a.charAt(this.f277914b);
        if (cCharAt != '\'' && cCharAt != '\"') {
            return null;
        }
        StringBuilder sb6 = new StringBuilder();
        this.f277914b++;
        int iIntValue = h().intValue();
        while (iIntValue != -1 && iIntValue != cCharAt) {
            if (iIntValue == 92) {
                iIntValue = h().intValue();
                if (iIntValue != -1) {
                    if (iIntValue == 10 || iIntValue == 13 || iIntValue == 12) {
                        iIntValue = h().intValue();
                    } else {
                        int iR2 = r(iIntValue);
                        if (iR2 != -1) {
                            for (int i16 = 1; i16 <= 5 && (iR = r((iIntValue = h().intValue()))) != -1; i16++) {
                                iR2 = (iR2 * 16) + iR;
                            }
                            sb6.append((char) iR2);
                        }
                    }
                }
            }
            sb6.append((char) iIntValue);
            iIntValue = h().intValue();
        }
        return sb6.toString();
    }

    public String t() {
        int i16;
        int i17;
        boolean zF = f();
        String str = this.f277913a;
        if (zF) {
            i17 = this.f277914b;
        } else {
            int i18 = this.f277914b;
            int iCharAt = str.charAt(i18);
            if (iCharAt == 45) {
                iCharAt = a();
            }
            if ((iCharAt < 65 || iCharAt > 90) && ((iCharAt < 97 || iCharAt > 122) && iCharAt != 95)) {
                i16 = i18;
            } else {
                int iA = a();
                while (true) {
                    if ((iA < 65 || iA > 90) && ((iA < 97 || iA > 122) && !((iA >= 48 && iA <= 57) || iA == 45 || iA == 95))) {
                        break;
                    }
                    iA = a();
                }
                i16 = this.f277914b;
            }
            this.f277914b = i18;
            i17 = i16;
        }
        int i19 = this.f277914b;
        if (i17 == i19) {
            return null;
        }
        String strSubstring = str.substring(i19, i17);
        this.f277914b = i17;
        return strSubstring;
    }

    public String u() {
        if (f()) {
            return null;
        }
        int i16 = this.f277914b;
        String str = this.f277913a;
        int iCharAt = str.charAt(i16);
        int i17 = i16;
        while (iCharAt != -1 && iCharAt != 59 && iCharAt != 125 && iCharAt != 33) {
            if (iCharAt == 10 || iCharAt == 13) {
                break;
            }
            if (!g(iCharAt)) {
                i17 = this.f277914b + 1;
            }
            iCharAt = a();
        }
        if (this.f277914b > i16) {
            return str.substring(i16, i17);
        }
        this.f277914b = i16;
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:598:0x0485, code lost:
    
        r2 = r4.f277983a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:599:0x0487, code lost:
    
        if (r2 == null) goto L604;
     */
    /* JADX WARN: Code restructure failed: missing block: B:601:0x048f, code lost:
    
        if (((java.util.ArrayList) r2).isEmpty() == false) goto L603;
     */
    /* JADX WARN: Code restructure failed: missing block: B:603:0x0492, code lost:
    
        r3 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:604:0x0494, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:605:0x0495, code lost:
    
        if (r3 != false) goto L607;
     */
    /* JADX WARN: Code restructure failed: missing block: B:606:0x0497, code lost:
    
        r1.add(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:607:0x049a, code lost:
    
        return r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:481:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:484:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:520:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:569:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:570:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:573:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:580:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:586:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:590:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:592:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:608:0x040b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:609:0x0485 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:618:0x0272 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v18, types: [j7.p] */
    /* JADX WARN: Type inference failed for: r11v19, types: [j7.j] */
    /* JADX WARN: Type inference failed for: r11v32, types: [j7.j] */
    /* JADX WARN: Type inference failed for: r11v33, types: [j7.j] */
    /* JADX WARN: Type inference failed for: r11v34, types: [j7.j] */
    /* JADX WARN: Type inference failed for: r11v35, types: [j7.j] */
    /* JADX WARN: Type inference failed for: r11v36, types: [j7.o] */
    /* JADX WARN: Type inference failed for: r11v37, types: [j7.o] */
    /* JADX WARN: Type inference failed for: r11v38, types: [j7.k] */
    /* JADX WARN: Type inference failed for: r11v40, types: [j7.m] */
    /* JADX WARN: Type inference failed for: r11v46, types: [j7.n] */
    /* JADX WARN: Type inference failed for: r11v50, types: [j7.n] */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v46 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v5, types: [j7.b, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List v() throws j7.a {
        /*
            Method dump skipped, instructions count: 1232
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j7.f.v():java.util.List");
    }
}
