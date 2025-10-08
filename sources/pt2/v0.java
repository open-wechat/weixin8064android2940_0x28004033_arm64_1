package pt2;

import android.widget.ImageView;

/* loaded from: classes.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f330705d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f330706e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.p f330707f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(String str, ImageView imageView, di5.p pVar) {
        super(0);
        this.f330705d = str;
        this.f330706e = imageView;
        this.f330707f = pVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002b A[PHI: r1 r3
  0x002b: PHI (r1v5 int) = (r1v4 int), (r1v8 int), (r1v8 int) binds: [B:5:0x001c, B:8:0x0025, B:9:0x0027] A[DONT_GENERATE, DONT_INLINE]
  0x002b: PHI (r3v3 int) = (r3v2 int), (r3v4 int), (r3v4 int) binds: [B:5:0x001c, B:8:0x0025, B:9:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() throws java.io.IOException {
        /*
            r12 = this;
            java.lang.String r0 = r12.f330705d
            android.graphics.BitmapFactory$Options r1 = com.tencent.mm.sdk.platformtools.x.j0(r0)
            r2 = 1280(0x500, float:1.794E-42)
            if (r1 == 0) goto L30
            int r3 = r1.outWidth
            int r1 = r1.outHeight
            int r4 = r3 * r1
            r5 = 1638400(0x190000, float:2.295887E-39)
            int r5 = r5 / r4
            double r4 = (double) r5
            double r4 = java.lang.Math.sqrt(r4)
            r6 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r6 <= 0) goto L1f
            goto L2b
        L1f:
            double r6 = (double) r3
            double r6 = r6 * r4
            int r3 = (int) r6
            double r6 = (double) r1
            double r4 = r4 * r6
            int r1 = (int) r4
            if (r3 >= r2) goto L2b
            if (r1 >= r2) goto L2b
            r1 = r2
            goto L2c
        L2b:
            r2 = r3
        L2c:
            r11 = r2
            r2 = r1
            r1 = r11
            goto L31
        L30:
            r1 = r2
        L31:
            r3 = 1
            r4 = 0
            android.graphics.Bitmap r7 = com.tencent.mm.sdk.platformtools.x.q(r0, r2, r1, r3, r4)
            if (r7 != 0) goto L6a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "source is null. file exit="
            r3.<init>(r4)
            boolean r4 = com.tencent.mm.vfs.w6.k(r0)
            r3.append(r4)
            java.lang.String r4 = " mediaPath="
            r3.append(r4)
            r3.append(r0)
            java.lang.String r0 = " targetHeight="
            r3.append(r0)
            r3.append(r2)
            java.lang.String r0 = " targetWidth="
            r3.append(r0)
            r3.append(r1)
            java.lang.String r0 = r3.toString()
            r1 = 0
            java.lang.String r2 = "WxMediaCropLayout"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r0, r1)
            goto L7f
        L6a:
            int r8 = r7.getWidth()
            int r9 = r7.getHeight()
            pt2.u0 r0 = new pt2.u0
            android.widget.ImageView r6 = r12.f330706e
            di5.p r10 = r12.f330707f
            r5 = r0
            r5.<init>(r6, r7, r8, r9, r10)
            ah0.v.V(r0)
        L7f:
            oh5.f0 r0 = oh5.f0.f319900a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: pt2.v0.invoke():java.lang.Object");
    }
}
