package ta5;

import java.io.IOException;
import java.util.HashMap;

/* loaded from: classes11.dex */
public class k extends h {

    /* renamed from: i */
    public static final HashMap f362897i;

    static {
        HashMap map = new HashMap(8);
        f362897i = map;
        map.put("amp", i.f362883a);
        map.put("apos", i.f362884b);
        map.put("gt", i.f362887e);
        map.put("lt", i.f362888f);
        map.put("quot", i.f362890h);
    }

    public Object g(char c16) throws IOException {
        char c17;
        StringBuilder sb6 = new StringBuilder();
        while (true) {
            c17 = c();
            if (!Character.isLetterOrDigit(c17) && c17 != '#') {
                break;
            }
            sb6.append(Character.toLowerCase(c17));
        }
        if (c17 != ';') {
            throw f("Missing ';' in XML entity: &" + ((Object) sb6));
        }
        String string = sb6.toString();
        if (string == null || string.isEmpty()) {
            return "";
        }
        if (string.charAt(0) == '#') {
            return new String(new int[]{(string.charAt(1) == 'x' || string.charAt(1) == 'X') ? Integer.parseInt(string.substring(2), 16) : Integer.parseInt(string.substring(1))}, 0, 1);
        }
        Character ch6 = (Character) f362897i.get(string);
        if (ch6 != null) {
            return ch6.toString();
        }
        return "&" + string + ';';
    }

    /* JADX WARN: Code restructure failed: missing block: B:112:0x004c, code lost:
    
        a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0053, code lost:
    
        return r5.toString();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object h() {
        /*
            r7 = this;
        L0:
            char r0 = r7.c()
            boolean r1 = java.lang.Character.isWhitespace(r0)
            if (r1 != 0) goto L0
            if (r0 == 0) goto L9f
            r1 = 39
            if (r0 == r1) goto L76
            r2 = 47
            if (r0 == r2) goto L73
            r3 = 33
            if (r0 == r3) goto L70
            r4 = 34
            if (r0 == r4) goto L76
            switch(r0) {
                case 60: goto L69;
                case 61: goto L66;
                case 62: goto L63;
                case 63: goto L60;
                default: goto L1f;
            }
        L1f:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
        L24:
            r5.append(r0)
            char r0 = r7.c()
            boolean r6 = java.lang.Character.isWhitespace(r0)
            if (r6 == 0) goto L36
            java.lang.String r0 = r5.toString()
            return r0
        L36:
            if (r0 == 0) goto L5b
            if (r0 == r1) goto L54
            if (r0 == r2) goto L4c
            r6 = 91
            if (r0 == r6) goto L4c
            r6 = 93
            if (r0 == r6) goto L4c
            if (r0 == r3) goto L4c
            if (r0 == r4) goto L54
            switch(r0) {
                case 60: goto L54;
                case 61: goto L4c;
                case 62: goto L4c;
                case 63: goto L4c;
                default: goto L4b;
            }
        L4b:
            goto L24
        L4c:
            r7.a()
            java.lang.String r0 = r5.toString()
            return r0
        L54:
            java.lang.String r0 = "Bad character in a name"
            ta5.b r0 = r7.f(r0)
            throw r0
        L5b:
            java.lang.String r0 = r5.toString()
            return r0
        L60:
            java.lang.Character r0 = ta5.i.f362889g
            return r0
        L63:
            java.lang.Character r0 = ta5.i.f362887e
            return r0
        L66:
            java.lang.Character r0 = ta5.i.f362886d
            return r0
        L69:
            java.lang.String r0 = "Misplaced '<'"
            ta5.b r0 = r7.f(r0)
            throw r0
        L70:
            java.lang.Character r0 = ta5.i.f362885c
            return r0
        L73:
            java.lang.Character r0 = ta5.i.f362891i
            return r0
        L76:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
        L7b:
            char r2 = r7.c()
            if (r2 == 0) goto L98
            if (r2 != r0) goto L88
            java.lang.String r0 = r1.toString()
            return r0
        L88:
            r3 = 38
            if (r2 != r3) goto L94
            java.lang.Object r2 = r7.g(r2)
            r1.append(r2)
            goto L7b
        L94:
            r1.append(r2)
            goto L7b
        L98:
            java.lang.String r0 = "Unterminated string"
            ta5.b r0 = r7.f(r0)
            throw r0
        L9f:
            java.lang.String r0 = "Misshaped element"
            ta5.b r0 = r7.f(r0)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ta5.k.h():java.lang.Object");
    }

    public void i(String str) {
        boolean z16;
        char c16;
        int length = str.length();
        char[] cArr = new char[length];
        for (int i16 = 0; i16 < length; i16++) {
            char c17 = c();
            if (c17 == 0) {
                return;
            }
            cArr[i16] = c17;
        }
        int i17 = 0;
        while (true) {
            int i18 = 0;
            int i19 = i17;
            while (true) {
                if (i18 >= length) {
                    z16 = true;
                    break;
                } else {
                    if (cArr[i19] != str.charAt(i18)) {
                        z16 = false;
                        break;
                    }
                    i19++;
                    if (i19 >= length) {
                        i19 -= length;
                    }
                    i18++;
                }
            }
            if (z16 || (c16 = c()) == 0) {
                return;
            }
            cArr[i17] = c16;
            i17++;
            if (i17 >= length) {
                i17 -= length;
            }
        }
    }
}
