package s44;

/* loaded from: classes10.dex */
public class p1 {

    /* renamed from: a, reason: collision with root package name */
    public int f351848a;

    /* renamed from: b, reason: collision with root package name */
    public int f351849b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f351850c = false;

    /* renamed from: d, reason: collision with root package name */
    public int f351851d;

    /* JADX WARN: Removed duplicated region for block: B:22:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0051 A[Catch: all -> 0x008b, TRY_ENTER, TryCatch #1 {all -> 0x008b, blocks: (B:8:0x0014, B:10:0x001c, B:13:0x0022, B:23:0x003a, B:32:0x0051, B:34:0x0078, B:35:0x007c, B:37:0x0082), top: B:48:0x0014 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List b(org.json.JSONArray r11) {
        /*
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>()
            if (r11 == 0) goto L94
            r1 = 0
            r2 = r1
        L9:
            int r3 = r11.length()
            if (r2 >= r3) goto L94
            java.lang.String r3 = r11.optString(r2)
            r4 = 0
            java.lang.String r5 = "-"
            java.lang.String[] r3 = r3.split(r5)     // Catch: java.lang.Throwable -> L8b
            if (r3 == 0) goto L8b
            int r5 = r3.length     // Catch: java.lang.Throwable -> L8b
            r6 = 2
            if (r5 == r6) goto L22
            goto L8b
        L22:
            r5 = r3[r1]     // Catch: java.lang.Throwable -> L8b
            java.text.SimpleDateFormat r6 = s44.r1.f351857b     // Catch: java.lang.Throwable -> L35
            java.util.Date r5 = r6.parse(r5)     // Catch: java.lang.Throwable -> L35
            java.util.Calendar r6 = java.util.Calendar.getInstance()     // Catch: java.lang.Throwable -> L35
            if (r5 != 0) goto L31
            goto L35
        L31:
            r6.setTime(r5)     // Catch: java.lang.Throwable -> L35
            goto L36
        L35:
            r6 = r4
        L36:
            if (r6 != 0) goto L39
            goto L8b
        L39:
            r5 = 1
            r3 = r3[r5]     // Catch: java.lang.Throwable -> L8b
            java.text.SimpleDateFormat r7 = s44.r1.f351857b     // Catch: java.lang.Throwable -> L4d
            java.util.Date r3 = r7.parse(r3)     // Catch: java.lang.Throwable -> L4d
            java.util.Calendar r7 = java.util.Calendar.getInstance()     // Catch: java.lang.Throwable -> L4d
            if (r3 != 0) goto L49
            goto L4d
        L49:
            r7.setTime(r3)     // Catch: java.lang.Throwable -> L4d
            goto L4e
        L4d:
            r7 = r4
        L4e:
            if (r7 != 0) goto L51
            goto L8b
        L51:
            s44.p1 r3 = new s44.p1     // Catch: java.lang.Throwable -> L8b
            r3.<init>()     // Catch: java.lang.Throwable -> L8b
            java.text.SimpleDateFormat r8 = s44.r1.f351856a     // Catch: java.lang.Throwable -> L8b
            r8 = 11
            int r9 = r6.get(r8)     // Catch: java.lang.Throwable -> L8b
            r10 = 12
            int r6 = r6.get(r10)     // Catch: java.lang.Throwable -> L8b
            int r9 = r9 * 60
            int r9 = r9 + r6
            r3.f351848a = r9     // Catch: java.lang.Throwable -> L8b
            int r6 = r7.get(r8)     // Catch: java.lang.Throwable -> L8b
            int r7 = r7.get(r10)     // Catch: java.lang.Throwable -> L8b
            int r6 = r6 * 60
            int r6 = r6 + r7
            r3.f351849b = r6     // Catch: java.lang.Throwable -> L8b
            if (r6 != 0) goto L7c
            r6 = 1440(0x5a0, float:2.018E-42)
            r3.f351849b = r6     // Catch: java.lang.Throwable -> L8b
        L7c:
            int r6 = r3.f351849b     // Catch: java.lang.Throwable -> L8b
            int r7 = r3.f351848a     // Catch: java.lang.Throwable -> L8b
            if (r6 >= r7) goto L8a
            r3.f351850c = r5     // Catch: java.lang.Throwable -> L8b
            r3.f351851d = r6     // Catch: java.lang.Throwable -> L8b
            int r6 = r6 + 1440
            r3.f351849b = r6     // Catch: java.lang.Throwable -> L8b
        L8a:
            r4 = r3
        L8b:
            if (r4 == 0) goto L90
            r0.add(r4)
        L90:
            int r2 = r2 + 1
            goto L9
        L94:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: s44.p1.b(org.json.JSONArray):java.util.List");
    }

    public boolean a(int i16) {
        int i17 = this.f351848a;
        boolean z16 = i16 >= i17 && i16 <= this.f351849b;
        if (!this.f351850c || z16) {
            return z16;
        }
        int i18 = i16 + 1440;
        return i18 >= i17 && i18 <= this.f351849b;
    }

    public String toString() {
        return "DD{bT=" + this.f351848a + ", eT=" + this.f351849b + ", iC=" + this.f351850c + ", oT=" + this.f351851d + '}';
    }
}
