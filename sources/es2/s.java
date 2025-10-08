package es2;

import java.util.HashMap;

/* loaded from: classes9.dex */
public abstract class s {

    /* renamed from: a */
    public static final r f223692a = new r(19968, 40869);

    /* renamed from: b */
    public static final r f223693b = new r(40870, 40907);

    /* renamed from: c */
    public static final r f223694c = new r(13312, 19893);

    /* renamed from: d */
    public static final r f223695d = new r(131072, 173782);

    /* renamed from: e */
    public static final r f223696e = new r(173824, 177972);

    /* renamed from: f */
    public static final r f223697f = new r(177984, 178205);

    /* renamed from: g */
    public static final r f223698g = new r(65, 90);

    /* renamed from: h */
    public static final r f223699h = new r(97, 122);

    /* renamed from: i */
    public static final r f223700i = new r(48, 57);

    /* renamed from: j */
    public static final gs2.b f223701j = new gs2.b();

    /* renamed from: k */
    public static final HashMap f223702k = new HashMap();

    /* renamed from: l */
    public static final HashMap f223703l = new HashMap();

    public static boolean a(char c16) {
        return f223692a.a(c16) || f223693b.a(c16) || f223694c.a(c16) || f223695d.a(c16) || f223696e.a(c16) || f223697f.a(c16);
    }

    public static boolean b(char c16) {
        return f223698g.a(c16) || f223699h.a(c16);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.String c(java.lang.String r6) {
        /*
            java.lang.StringBuffer r0 = new java.lang.StringBuffer
            r0.<init>()
            char[] r6 = r6.toCharArray()
            int r1 = r6.length
            r2 = 0
        Lb:
            if (r2 >= r1) goto L31
            char r3 = r6[r2]
            boolean r4 = a(r3)
            if (r4 == 0) goto L2b
            java.util.HashMap r4 = es2.s.f223702k
            java.lang.String r5 = java.lang.String.valueOf(r3)
            java.lang.Object r4 = r4.get(r5)
            java.lang.String r4 = (java.lang.String) r4
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.K0(r4)
            if (r5 != 0) goto L2b
            r0.append(r4)
            goto L2e
        L2b:
            r0.append(r3)
        L2e:
            int r2 = r2 + 1
            goto Lb
        L31:
            java.lang.String r6 = r0.toString()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: es2.s.c(java.lang.String):java.lang.String");
    }
}
