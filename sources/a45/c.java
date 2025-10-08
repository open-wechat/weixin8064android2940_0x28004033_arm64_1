package a45;

/* loaded from: classes10.dex */
public class c extends a {

    /* renamed from: a, reason: collision with root package name */
    public final String f992a;

    /* renamed from: b, reason: collision with root package name */
    public int f993b = 104857600;

    /* renamed from: c, reason: collision with root package name */
    public int f994c = 2048;

    /* renamed from: d, reason: collision with root package name */
    public int f995d = 2048;

    /* renamed from: e, reason: collision with root package name */
    public int f996e = 0;

    /* renamed from: f, reason: collision with root package name */
    public b f997f;

    public c(String str) {
        this.f992a = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(a45.b r8) {
        /*
            r7 = this;
            r7.f997f = r8
            java.lang.String r0 = "MicroMsg.ImageBoundaryCheck"
            r1 = 0
            if (r8 != 0) goto Ld
            java.lang.String r8 = "dz[callback is null]"
            com.tencent.mm.sdk.platformtools.m2.s(r0, r8, r1)
            goto L64
        Ld:
            java.lang.String r8 = r7.f992a
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r8)
            if (r2 == 0) goto L1a
            java.lang.String r2 = "dz[check image but path is null or nil]"
            com.tencent.mm.sdk.platformtools.m2.s(r0, r2, r1)
        L1a:
            long r2 = com.tencent.mm.vfs.w6.l(r8)
            int r2 = (int) r2
            r7.f996e = r2
            android.graphics.BitmapFactory$Options r2 = new android.graphics.BitmapFactory$Options
            r2.<init>()
            r3 = 1
            r2.inJustDecodeBounds = r3
            com.tencent.mm.graphics.e.d(r8, r2)
            int r8 = r2.outWidth
            int r2 = r2.outHeight
            int r4 = r7.f996e
            int r5 = r7.f993b
            r6 = 0
            if (r4 > r5) goto L41
            if (r4 >= 0) goto L3b
            r4 = r3
            goto L3c
        L3b:
            r4 = r6
        L3c:
            if (r4 == 0) goto L3f
            goto L41
        L3f:
            r4 = r3
            goto L42
        L41:
            r4 = r6
        L42:
            int r5 = r7.f994c
            if (r8 > r5) goto L4a
            int r8 = r7.f995d
            if (r2 <= r8) goto L4b
        L4a:
            r4 = r6
        L4b:
            if (r4 == 0) goto L53
            java.lang.String r8 = "dz[status ok]"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r8, r1)
            goto L54
        L53:
            r6 = r3
        L54:
            if (r6 == 0) goto L5f
            if (r6 == r3) goto L59
            goto L64
        L59:
            a45.b r8 = r7.f997f
            r8.b()
            goto L64
        L5f:
            a45.b r8 = r7.f997f
            r8.a(r7)
        L64:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: a45.c.a(a45.b):void");
    }
}
